# Documentación del proyecto: Proyecto_entorno

Proyecto de equipo: máquina virtual Linux (Ubuntu), entorno de desarrollo Java, Git/GitHub y copias de seguridad.

> Las capturas están en la carpeta `imgs/`, junto a este archivo. Antes de entregar, comprobar que no muestran contraseñas, tokens ni datos sensibles (RG-05).

## Índice

1. [Resumen de fases](#1-resumen-de-fases)
2. [Fase 0 y 1: Planificación y creación de la máquina virtual](#2-fase-0-y-1-planificación-y-creación-de-la-máquina-virtual)
3. [Optimización e integración (Guest Additions)](#3-optimización-e-integración-guest-additions)
4. [Fase 2: Punto de recuperación](#4-fase-2-punto-de-recuperación-sir-03)
5. [Fase 3: Sistema de archivos y almacenamiento](#5-fase-3-sistema-de-archivos-y-almacenamiento-sir-04-y-sir-05)
6. [Fase 4: Entorno de desarrollo](#6-fase-4-entorno-de-desarrollo-edd-01-y-edd-02)
7. [Fase 5: Git y repositorio](#7-fase-5-git-y-repositorio-edd-06-y-edd-07)
8. [Fase 6: Análisis, depuración y pruebas](#8-fase-6-análisis-depuración-y-pruebas-edd-03-04-y-05)
9. [Fase 7: Documentación e integración continua](#9-fase-7-documentación-e-integración-continua-edd-08)
10. [Fase 8: Copia de seguridad y automatización](#10-fase-8-copia-de-seguridad-y-automatización-sir-06)
11. [Errores encontrados y soluciones](#11-errores-encontrados-y-soluciones)

---

## 1. Resumen de fases

| Fase | Contenido                             | Requisitos     | Estado                                              |
| ---- | ------------------------------------- | -------------- | --------------------------------------------------- |
| 0    | Planificación de recursos             | SIR-01         | Hecha                                               |
| 1    | Crear la VM e instalar Ubuntu         | SIR-02         | Hecha                                               |
| 2    | Punto de recuperación (snapshot)      | SIR-03         | Hecha (falta la captura de la restauración)         |
| 3    | Sistema de archivos y almacenamiento  | SIR-04, SIR-05 | Hecha                                               |
| 4    | Entorno de desarrollo (JDK + VS Code) | EDD-01, EDD-02 | Hecha (falta documentar `Hola.java` y `tasks.json`) |
| 5    | Git y repositorio                     | EDD-06, EDD-07 | Hecha (falta README.md)                             |
| 6    | Análisis, depuración y pruebas        | EDD-03, 04, 05 | Pendiente de documentar                             |
| 7    | Javadoc e integración continua        | EDD-08         | Pendiente de documentar                             |
| 8    | Copia de seguridad y automatización   | SIR-06         | Hecha (falta evaluar rsync / Déjà Dup)              |

---

## 2. Fase 0 y 1: Planificación y creación de la máquina virtual

### 2.1 Recursos asignados y justificación (SIR-01)

| Recurso | Valor elegido  | Justificación                                                                                                                             |
| ------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| RAM     | 3 GB (3016 MB) | El equipo anfitrión tiene 8 GB. No es recomendable usar más del 50 % del anfitrión y 2 GB es el mínimo, así que se eligió un punto medio. |
| CPU     | 1 núcleo       | Con 1 o 2 CPU basta para pruebas.                                                                                                         |
| Disco   | 110 GB (VDI)   | El anfitrión tiene 512 GB, por lo que no resulta una cantidad invasiva.                                                                   |

### 2.2 Datos de la VM (SIR-02)

| Parámetro        | Valor                              |
| ---------------- | ---------------------------------- |
| Nombre de la VM  | `Proyecto_entorno`                 |
| Hipervisor       | Oracle VirtualBox                  |
| ISO              | `ubuntu-26.04.1-desktop-amd64.iso` |
| Nombre de host   | `Proyectoentorno`                  |
| Usuario          | `usuario`                          |
| Formato de disco | VDI (VirtualBox Disk Image)        |
| Instalación      | Desatendida (_unattended_)         |

### 2.3 Asistente de creación de la VM

Nombre de la VM, carpeta, imagen ISO y sistema operativo:

![Nombre de la VM e imagen ISO](imgs/vm_nombre_iso.png)

Instalación desatendida: usuario, nombre de host y dominio:

![Usuario y nombre de host de la instalación desatendida](imgs/vm_usuario_instalacion.png)

Hardware virtual: 3016 MB de memoria base y 1 CPU:

![Memoria base y número de CPU](imgs/vm_hardware.png)

Disco duro virtual (VDI) de 110 GB:

![Disco duro virtual](imgs/vm_disco.png)

### 2.4 Configuración de Ubuntu

Servicios de ubicación activados:

![Servicios de ubicación](imgs/ubuntu_ubicacion.png)

Aspecto de Ubuntu: estilo predeterminado y color de resalte naranja:

![Aspecto de Ubuntu](imgs/ubuntu_aspecto.png)

Idioma: Español (España).

![Idioma del sistema](imgs/ubuntu_idioma.png)

Distribución del teclado: Español estándar.

![Distribución del teclado](imgs/ubuntu_teclado.png)

---

## 3. Optimización e integración (Guest Additions)

Después de instalar Ubuntu se añadieron las Guest Additions de VirtualBox (versión 7.2.22).

Funciones activadas:

- **Guest Additions:** se comprobó con `lsmod | grep vbox` que el módulo `vboxguest` está cargado.
- **Resolución dinámica:** ajuste automático al cambiar el tamaño de la ventana.
- **Portapapeles bidireccional:** intercambio de texto entre anfitrión y VM.

![Módulo vboxguest cargado](imgs/guest_additions_lsmod.png)

### 3.1 Dependencias

Se instalan las herramientas necesarias para compilar los módulos:

```bash
sudo su
apt update
apt install build-essential dkms linux-headers-$(uname -r)
usermod -aG vboxsf $USER
```

![sudo su y apt update](imgs/terminal_sudo_su_apt_update.png)

![Instalación de build-essential, dkms y linux-headers](imgs/apt_install_build_essential_dkms.png)

![Usuario añadido al grupo vboxsf](imgs/usermod_vboxsf.png)

Instalación de las dependencias en la VM en ejecución:

![Instalación de dependencias en la VM](imgs/vm_instalacion_dependencias.png)

Las dependencias ya estaban en su versión más reciente:

![Dependencias ya instaladas](imgs/apt_install_dependencias_ok.png)

### 3.2 Instalación desde VirtualBox

En VirtualBox: **Dispositivos → Insertar imagen de CD de los complementos del invitado** y se ejecuta el instalador.

![Menú Dispositivos y unidades ópticas](imgs/menu_dispositivos_unidades_opticas.png)

![Insertar imagen de CD de los complementos del invitado](imgs/menu_insertar_cd_guest_additions.png)

![Instalador de las Guest Additions](imgs/instalador_guest_additions.png)

### 3.3 Carpeta compartida

Con la VM apagada: **Configuración → Carpetas compartidas → Añadir**, eligiendo la carpeta del anfitrión (nombre `carpeta_compartida`) y marcando _Automontar_ y _Hacer permanente_.

![Configuración de carpetas compartidas en VirtualBox](imgs/vbox_carpetas_compartidas.png)

![Diálogo para añadir la carpeta compartida](imgs/vbox_anadir_carpeta.png)

Propiedades de la carpeta compartida dentro de Ubuntu:

![Propiedades de la carpeta compartida](imgs/carpeta_compartida_propiedades.png)

### 3.4 Carpeta compartida con VMware (alternativa)

En VMware la carpeta se monta con `vmhgfs-fuse`:

```bash
vmhgfs-fuse .host:/ /mnt/hgfs -o uid=1000
```

![Montaje con vmhgfs-fuse](imgs/vmhgfs_fuse.png)

---

## 4. Fase 2: Punto de recuperación (SIR-03)

Se creó una instantánea desde **Máquina → Tomar instantánea** con el nombre `Fase2:Punto de recuperacion`.

![Menú Máquina, Tomar instantánea](imgs/menu_tomar_instantanea.png)

![Nombre de la instantánea](imgs/snapshot_nombre.png)

Para demostrar la recuperación: instalar un paquete, restaurar la instantánea y comprobar que el cambio desaparece.

> Pendiente: añadir las capturas de la restauración y de la comprobación posterior.

---

## 5. Fase 3: Sistema de archivos y almacenamiento (SIR-04 y SIR-05)

### 5.1 Directorios y búsqueda (SIR-04)

```bash
ls /                                   # estructura general
df -T                                  # sistemas de archivos montados y su tipo
find / -name "*.conf" 2>/dev/null | head
sudo apt install plocate
locate nombre
```

Estructura general del sistema de archivos:

![Contenido del directorio raíz](imgs/ls_raiz.png)

Sistemas de archivos montados y su tipo. El sistema raíz está en `/dev/sda2` con formato **ext4**:

![df -T](imgs/df_T.png)

Búsqueda de ficheros `.conf` con `find`:

![find de archivos .conf](imgs/find_conf.png)

`locate` no estaba instalado, así que se instaló el paquete `plocate`:

![locate no encontrado e instalación de plocate](imgs/locate_instalar_plocate.png)

![locate nombre](imgs/locate_nombre.png)

#### Directorios principales

| Directorio       | Función                                  |
| ---------------- | ---------------------------------------- |
| `/bin`, `/sbin`  | Ejecutables básicos del sistema          |
| `/boot`          | Archivos de arranque y kernel            |
| `/dev`           | Archivos de dispositivos                 |
| `/etc`           | Archivos de configuración                |
| `/home`          | Directorios de los usuarios              |
| `/lib`, `/lib64` | Bibliotecas del sistema                  |
| `/media`, `/mnt` | Puntos de montaje de medios y discos     |
| `/opt`           | Software adicional                       |
| `/proc`, `/sys`  | Información del kernel y de los procesos |
| `/root`          | Directorio del administrador             |
| `/run`, `/tmp`   | Datos temporales                         |
| `/usr`           | Programas y recursos de usuario          |
| `/var`           | Datos variables (logs, caché)            |

#### Comparativa de sistemas de archivos

| Sistema | Uso habitual              | Características                                           |
| ------- | ------------------------- | --------------------------------------------------------- |
| ext4    | Linux                     | Journaling, estable, el predeterminado en Ubuntu          |
| NTFS    | Windows                   | Permisos y cifrado, soporte en Linux mediante controlador |
| FAT32   | Pendrives, compatibilidad | Muy compatible, archivos de hasta 4 GB                    |
| XFS     | Servidores                | Buen rendimiento con ficheros grandes                     |

### 5.2 Disco virtual adicional (SIR-05)

#### Añadir el disco en VirtualBox

Con la VM apagada y después de hacer un snapshot, en **Configuración → Almacenamiento** se añade un segundo disco virtual al controlador SATA.

![Configuración de almacenamiento](imgs/vbox_almacenamiento.png)

![Selector de disco duro](imgs/selector_disco_duro.png)

Se creó `Proyecto_entorno_1.vdi` de **25 GB**:

![Selector de medio con el disco nuevo sin conectar](imgs/selector_medio_disco_nuevo.png)

![Controlador SATA con los dos discos](imgs/almacenamiento_sata_dos_discos.png)

#### Localizar el disco

Con `lsblk` y `sudo fdisk -l` el disco nuevo aparece como `/dev/sdb` (25 GiB):

![lsblk](imgs/lsblk.png)

![sudo fdisk -l (1/3)](imgs/fdisk_l_1.png)

![sudo fdisk -l (2/3)](imgs/fdisk_l_2.png)

![sudo fdisk -l (3/3)](imgs/fdisk_l_3.png)

#### Partición, sistema de archivos y montaje

Creación de la partición con `fdisk`:

![fdisk: nueva partición](imgs/fdisk_particion.png)

Creación del sistema de archivos ext4:

```bash
sudo mkfs.ext4 /dev/sdb
```

![mkfs.ext4](imgs/mkfs_ext4.png)

Creación del punto de montaje y montaje:

```bash
sudo mkdir /mnt/datos
sudo mount /dev/sdb /mnt/datos
df -h
```

![mkdir /mnt/datos](imgs/mkdir_mnt_datos.png)

![ls /mnt](imgs/ls_mnt.png)

![mount](imgs/mount_sdb.png)

Resultado: `/dev/sdb` de 25 GB montado en `/mnt/datos`.

![df -h](imgs/df_h.png)

> Nota: la guía propone crear antes una partición (`sudo fdisk /dev/sdb` → `n, p, 1, Enter, Enter, w`) y formatear `/dev/sdb1`. En esta práctica se formateó el disco completo (`/dev/sdb`). Ambas opciones son válidas, pero con partición es la forma más habitual.

El mismo proceso puede hacerse con herramientas gráficas (Discos de GNOME o GParted).

---

## 6. Fase 4: Entorno de desarrollo (EDD-01 y EDD-02)

### 6.1 JDK

```bash
sudo apt install -y openjdk-17-jdk
java -version
javac -version
```

![Instalación de openjdk-17-jdk](imgs/jdk_instalacion.png)

Versión instalada: OpenJDK 17.0.21.1.

![java -version y javac -version](imgs/java_version.png)

### 6.2 Visual Studio Code

```bash
sudo snap install code --classic
```

![Instalación de VS Code con snap](imgs/snap_install_code.png)

### 6.3 Extensiones

Vista inicial del gestor de extensiones:

![Extensiones de VS Code, vista inicial](imgs/vscode_extensiones_inicio.png)

Se instaló _Extension Pack for Java_, que incluye Debugger for Java, Gradle for Java y Language Support for Java (Red Hat). También se instalaron _Django_ y _Auto Rename Tag_. Para demostrar la gestión de extensiones se desinstaló alguna de las que no se usan.

![Extensiones instaladas](imgs/vscode_extensiones_java.png)

### 6.4 Personalización

Se cambió el tema de color (_Platzi Theme_).

![Tema de VS Code](imgs/vscode_tema.png)

> Pendiente: documentar la fuente, los atajos y la tarea de `.vscode/tasks.json`.

### 6.5 Actualizaciones

> Pendiente: documentar las opciones de actualización de VS Code y de las extensiones.

### 6.6 Recorrido completo del código (EDD-02)

```bash
javac Hola.java     # genera Hola.class (bytecode)
javap -c Hola       # inspecciona el código intermedio
java Hola           # lo ejecuta la JVM
```

Flujo: **código fuente (`.java`) → compilador (`javac`) → bytecode (`.class`) → máquina virtual de Java (JVM) → ejecución**. El bytecode no depende de la plataforma, y por eso el mismo `.class` se ejecuta en cualquier sistema que tenga una JVM.

> Pendiente: añadir las capturas de `Hola.java`.

---

## 7. Fase 5: Git y repositorio (EDD-06 y EDD-07)

### 7.1 Instalación y configuración

```bash
sudo apt install -y git
git config --global user.name "Tu Nombre"
git config --global user.email "tu@correo.com"
```

![Instalación de git](imgs/git_instalacion.png)

### 7.2 Repositorio

1. Se hizo fork del repositorio entregado y se clonó en la VM.
2. Se creó la rama `dev` (develop). La rama `main` no se toca directamente.

```bash
git clone https://github.com/<usuario>/EDD-SIR.git
cd EDD-SIR
git checkout -b dev
git push -u origin dev
```

Configuración de git y clonado del repositorio (como root):

![git config y git clone](imgs/git_config_clone.png)

![cd EDD-SIR y git checkout -b dev](imgs/git_checkout_dev_root.png)

Clonado desde el usuario normal:

![git clone con el usuario](imgs/git_clone_usuario.png)

![git checkout -b dev con el usuario](imgs/git_checkout_dev_usuario.png)

Subida de la rama `dev` (con el error de escritura, ver el apartado de errores):

![git push -u origin dev](imgs/git_push_error.png)

3. Se trabaja con ramas de funcionalidad que salen de `dev` (`feature/...`, `fix/...`), con commits descriptivos, y se fusionan en `dev`. Solo se pasa a `main` cuando está estable.

### 7.3 Protección de ramas

Se añadió un **ruleset** en GitHub (`protect main`, estado _Active_) que protege `main` y `dev` para evitar cambios accidentales.

![Ruleset de GitHub](imgs/github_ruleset.png)

### 7.4 Cuenta de GitHub

La cuenta de GitHub está configurada tanto en VS Code como en Firefox.

![Panel de GitHub en Firefox](imgs/github_dashboard.png)

### 7.5 README.md

> Pendiente: crear el `README.md` explicando cómo preparar el entorno, ejecutar la aplicación y lanzar las pruebas.

---

## 8. Fase 6: Análisis, depuración y pruebas (EDD-03, 04 y 05)

> Pendiente de completar con capturas y resultados. Pasos a documentar:

1. **Análisis:** ejecutar la aplicación, anotar las incidencias y definir casos de prueba que las reproduzcan.
2. **Depuración en VS Code:** puntos de ruptura (F9), ejecución paso a paso, inspección de variables y modificación temporal de valores.
3. **Corrección y refactorización acotada**, sin cambiar el comportamiento esperado.
4. **Pruebas unitarias con JUnit:**

```bash
sudo apt install -y maven
mvn test
```

Comprobar que las pruebas se ejecutan en lote. El `pom.xml` se ha actualizado a la última versión.

---

## 9. Fase 7: Documentación e integración continua (EDD-08)

> Pendiente de completar.

1. **Javadoc** en clases y métodos públicos y generación con `mvn javadoc:javadoc`.
2. **GitHub Actions** en `.github/workflows/`:
   - Un flujo que ejecuta las pruebas al abrir o actualizar un _pull request_.
   - Un flujo que genera la documentación y una _release_ al integrar en `main`.

---

## 10. Fase 8: Copia de seguridad y automatización (SIR-06)

### 10.1 Copia y restauración

```bash
sudo tar -czvf backup_proyecto.tar.gz ~/EDD-SIR/
mkdir -p ~/restauracion
tar -xzvf backup_proyecto.tar.gz -C ~/restauracion
```

La copia incluye el contenido del repositorio (`hola.txt`, `.gitignore` y la carpeta `.git`).

![Copia con tar](imgs/tar_backup.png)

![Creación de la carpeta de restauración](imgs/mkdir_restauracion.png)

Restauración en `~/restauracion`. Hay que comprobar que lo restaurado coincide con el original:

![Restauración con tar](imgs/tar_restauracion.png)

### 10.2 Automatización con cron

```bash
crontab -e
# Copia diaria a las 22:00
0 22 * * * tar -czf ~/backup_$(date +\%F).tar.gz ~/proyecto
```

![crontab -e](imgs/crontab_e.png)

![Editor nano con la tarea programada](imgs/crontab_nano.png)

> Aviso: la ruta del `crontab` apunta a `~/proyecto`, pero el repositorio está en `~/EDD-SIR`. Hay que cambiarla a `~/EDD-SIR` para que la copia programada funcione.

### 10.3 Utilidad de gestión de información

> Pendiente: evaluar `rsync` o Déjà Dup y documentar qué ofrece (copias incrementales, sincronización, programación, etc.).

---

## Autoría

Reparto de tareas entre los miembros del equipo, con la autoría reflejada en los commits.

| Miembro               |
| --------------------- |
| Adrian Sanchez Moron  |
| Pablo Martinez Adones |
