# Incidencias del Proyecto EDD-SIR

Registro de los errores encontrados durante la puesta en marcha del entorno de desarrollo, con su causa y la solución aplicada.

## Índice

1. [Primer error: VirtualBox no carga el driver del kernel (Secure Boot)](#primer-error-virtualbox-no-carga-el-driver-del-kernel-secure-boot)
2. [Segundo error: rechazo del push a `dev` por el ruleset de protección de ramas](#segundo-error-rechazo-del-push-a-dev-por-el-ruleset-de-protección-de-ramas)

---

## Primer error: VirtualBox no carga el driver del kernel (Secure Boot)

![Error de VirtualBox: Kernel driver not installed (rc=-1908)](imgs/error-virtualbox-rc1908.png)

### Descripción del problema

Al intentar arrancar la máquina virtual, VirtualBox mostraba el mensaje:

```
Kernel driver not installed (rc=-1908)
VERR_VM_DRIVER_NOT_INSTALLED (-1908) - The support driver is not installed.
On linux, open returned ENOENT.
```

El error indicaba que el módulo del kernel de VirtualBox (`vboxdrv`) no se podía cargar.

### Causa

- **Secure Boot activado.** Con Secure Boot, Ubuntu solo carga módulos del kernel firmados con una clave de confianza. Los módulos de VirtualBox se compilan en el propio equipo, por lo que es necesario firmarlos y registrar esa clave (MOK) durante el arranque.
- **Instalación inicial incompleta.** Faltaban los archivos `/sbin/vboxconfig` y `vboxdrv.sh`, por lo que no se podían compilar ni firmar los módulos.

### Solución aplicada

1. **Identificar el problema.** Al ejecutar `modprobe vboxdrv` se obtuvo el mensaje `Key was rejected by service`, lo que confirmó que Secure Boot bloqueaba el módulo.

```bash
sudo modprobe vboxdrv
```

2. **Reinstalar VirtualBox.** Se eliminó VirtualBox y se volvió a instalar desde los repositorios, para que existieran los scripts necesarios y se pudiera crear la clave de Secure Boot (se solicita una contraseña de 8 a 16 caracteres).

3. **Comprobar dependencias.** Se verificó que las cabeceras del kernel estaban instaladas y que `dpkg` no estaba bloqueado.

```bash
sudo dpkg --configure -a
```

4. **Compilar y firmar los módulos.** Se ejecutó `vboxconfig`, que compiló y firmó los módulos correctamente.

```bash
sudo /sbin/vboxconfig
```

5. **Verificar el registro de la clave.** Se comprobó que la clave había quedado pendiente de registrar en el siguiente arranque.

```bash
mokutil --list-new
```

### Pasos finales pendientes

1. Reiniciar el equipo:

```bash
reboot
```

2. En la pantalla azul de gestión de claves (MOK Manager), seguir la secuencia: **Enroll MOK → Continue → Yes → introducir la contraseña → Reboot**.

3. Una vez iniciado Ubuntu, ejecutar de nuevo `vboxconfig` y comprobar que los módulos están cargados:

```bash
sudo /sbin/vboxconfig
lsmod | grep vbox
```

Deben aparecer los módulos `vboxdrv`, `vboxnetflt` y `vboxnetadp`.

### Resultado esperado

Tras registrar la clave y reiniciar, los módulos de VirtualBox se cargan sin errores y la máquina virtual puede arrancar con normalidad.

---

## Segundo error: rechazo del `push` a `dev` por el ruleset de protección de ramas

### Descripción del problema

Desde la máquina virtual, al intentar subir cambios directamente a la rama `dev` con `git push`, el repositorio remoto rechazó la operación y devolvió un error. El rechazo no se debía a un fallo de Git ni de la configuración de la VM, sino a una restricción del propio repositorio en GitHub.

### Causa

Habíamos configurado previamente un _ruleset_ (`protect main/dev`) que protegía las ramas `main` y `dev`. Con esta regla no se puede hacer `push` directo a ninguna de las dos, y los cambios solo pueden incorporarse mediante una rama `feature` y su correspondiente _pull request_. El objetivo era mantener un flujo de trabajo ordenado y evitar modificaciones directas sobre las ramas principales.

### Solución aplicada

Como en esta fase del proyecto necesitábamos trabajar directamente sobre `dev` y de forma ágil, decidimos **retirar la protección de la rama `dev`** en la configuración del ruleset. De este modo ya se pueden subir cambios a `dev` sin crear ramas intermedias. La rama `main` mantiene su protección.

![Configuración del ruleset protect main/dev con `main` como única rama objetivo](imgs/ruleset-protect-main-dev.png)

_Configuración final del ruleset: el estado es_ Active _y la única rama objetivo es_ `main`_._

### Resultado

Tras desactivar la protección, el `push` a `dev` se realizó correctamente desde la máquina virtual.

### Conclusión / lección aprendida

Las reglas de protección de ramas son útiles para controlar el flujo de trabajo, pero deben ajustarse al ritmo y al tamaño del equipo. Si en el futuro se quiere volver a un flujo más estricto, se puede reactivar la protección de `dev` y trabajar con ramas `feature` y _pull requests_.
