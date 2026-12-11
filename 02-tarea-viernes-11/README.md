# UP3 – Actividad final de repaso

Entornos de Desarrollo - 1.º DAM/DAW - Curso 2026/2027  


## Realización de la actividad

El trabajo se realizará de forma individual durante las dos horas de clase. Puedes consultar los apuntes y el solucionario de la actividad anterior. El uso de IA será penalizado e incluso supondrá la invalidación de la tarea.

Los diagramas se realizarán a mano, en papel, utilizando la notación UML estudiada. 

Identifica cada hoja con tu nombre, apellidos y número de ejercicio. Durante la clase deberás poder explicar el diseño y realizar las modificaciones que se te soliciten.

## Normas de entrega y presentación del repositorio

El repositorio será individual, privado y deberá llamarse exactamente:

`ed-up3-tarea-viernes-11-apellido-nombre`

Por ejemplo, Pedro García López utilizará `ed-up3-tarea-viernes-11-garcia-pedro`. Utiliza el primer apellido y el nombre, en minúsculas, sin espacios, tildes ni caracteres especiales y separados por guiones.

**No se aceptarán entregas que incumplan la nomenclatura solicitada.** Comprueba el nombre antes de entregar en Aules.

GitHub se utiliza en este módulo como herramienta de trabajo académico y de preparación para el entorno profesional. Se exige una documentación ordenada, una redacción correcta y una presentación cuidada. No incluyas fotografías, archivos, comentarios ni otros contenidos ajenos a la actividad.

Respeta la estructura de carpetas y los nombres de los archivos proporcionados. No elimines los enunciados; incorpora las respuestas en el apartado Resolución.

## Preparación del repositorio: pasos que debes seguir

Trabajarás con una copia local de mi repositorio. Después la vincularás a tu propio repositorio privado. No utilices Fork ni descargues el ZIP.

### 1. Clonar el repositorio de trabajo

Abre Git Bash o una terminal en tu carpeta de Entornos de Desarrollo. Comprueba que Git está instalado:

```bash
git --version
```

Ejecuta los siguientes comandos, sustituyendo `apellido-nombre` por tu primer apellido y nombre en los dos comandos:

```bash
git clone https://github.com/SilviaIESMutxamel/entornos-desarrollo-up3.git ed-up3-tarea-viernes-11-apellido-nombre
cd ed-up3-tarea-viernes-11-apellido-nombre
git status
```

Por ejemplo, Pedro García López ejecutaría:

```bash
git clone https://github.com/SilviaIESMutxamel/entornos-desarrollo-up3.git ed-up3-tarea-viernes-11-garcia-pedro
cd ed-up3-tarea-viernes-11-garcia-pedro
```

Git crea la carpeta local automáticamente. No debes crearla antes ni ejecutar `git init`.

Se descargarán las dos carpetas de la unidad. La carpeta `01-soluciones-tarea-viernes-4-diciembre` es material de consulta y no debe modificarse. Todo tu trabajo se realizará en `02-tarea-viernes-11`.

### 2. Crear tu repositorio privado en GitHub

Entra en tu cuenta personal de GitHub y pulsa New repository. Escribe exactamente el mismo nombre que has utilizado al clonar:

`ed-up3-tarea-viernes-11-apellido-nombre`

Selecciona Private. No añadas README, .gitignore ni licencia. El repositorio debe estar vacío. Pulsa Create repository y copia su dirección HTTPS.

Desde Settings → Collaborators → Add people, invítame (cuenta `SilviaIESMutxamel`). No compartas tu contraseña ni tus credenciales.

### 3. Cambiar el remoto origin

En la terminal de la carpeta clonada, consulta el remoto actual:

```bash
git remote -v
```

Verás la dirección del repositorio de la profesora. Cambia el destino de las subidas:

```bash
git remote set-url origin URL_DE_TU_REPOSITORIO_PRIVADO
git remote -v
```

Sustituye `URL_DE_TU_REPOSITORIO_PRIVADO` por la dirección HTTPS que acabas de copiar. Por ejemplo, si el usuario de GitHub de Pedro fuera `pedro-ejemplo`, el comando sería:

```bash
git remote set-url origin https://github.com/pedro-ejemplo/ed-up3-tarea-viernes-11-garcia-pedro.git
```

Es solo un ejemplo: utiliza tu usuario real. Comprueba que tanto fetch como push apuntan a tu repositorio privado, no al de la profesora.

### 4. Configurar tu identidad

```bash
git config --local user.name "Nombre Apellidos"
git config --local user.email "correo-asociado-a-GitHub"
git config --local user.name
git config --local user.email
```

Introduce tus datos reales y tu correo verificado en GitHub (o tu dirección noreply). Esta configuración identifica tus commits; no sirve para iniciar sesión.

### 5. Realizar la primera subida

```bash
git branch --show-current
git push -u origin main
```

Si la rama no se llama `main`, sustituye `main` por el nombre que te haya mostrado el primer comando. Si se solicita autenticación, utiliza tu propia cuenta de GitHub.

Comprueba desde el navegador que las dos carpetas aparecen en tu repositorio privado. No continúes hasta que hayas comprobado que el remoto y la subida son correctos.

### 6. Abrir la actividad y comenzar

Abre la carpeta clonada en Visual Studio Code (Archivo → Abrir carpeta), o ejecuta `code .` si tienes disponible ese comando. Entra en `02-tarea-viernes-11`, abre su README y sustituye el texto del apartado Alumno/a por tu nombre y apellidos.

Registra esta primera modificación desde la raíz del repositorio:

```bash
git add 02-tarea-viernes-11/README.md
git commit -m "Identificar al alumno en el README"
git push
```

Abre los ejercicios desde el índice siguiente. Trabaja sobre los archivos locales y registra tus avances conforme los completes.

## Ejercicios

| Ejercicio | Contenido |
| --- | --- |
| 1 | [Del código Java al diagrama UML](docs/ejercicio01.md) |
| 2 | [Relaciones y multiplicidades](docs/ejercicio02.md) |
| 3 | [Herencia, clases abstractas e interfaces](docs/ejercicio03.md) |
| 4 | [Modelado de un sistema sencillo](docs/ejercicio04.md) |
| 5 | [Interpretación de un diagrama de clases](docs/ejercicio05.md) |
| 6 | [Modelado de un sistema completo](docs/ejercicio06.md) |
| 7 | [Del diagrama UML al código Java](docs/ejercicio07.md) |
| 8 | [Interpretación de un diagrama: tienda online](docs/ejercicio08.md) |
| 9 | [Gestión de un blog](docs/ejercicio09.md) |
| 10 | [Organización cultural y préstamos](docs/ejercicio10.md) |

Durante la sesión debes completar, como mínimo, los ejercicios 1 a 4. Continúa con los ejercicios 5 y 6. El ejercicio 7 queda como ampliación para quienes terminen antes; se retomará en la siguiente sesión. Los ejercicios 8, 9 y 10 son material complementario de preparación del examen; puedes realizarlos si terminas antes o en una sesión posterior.

## Documentación de los ejercicios

Los diagramas de los ejercicios 1, 2, 3, 4, 6, 9 y 10 se dibujarán en papel. Una vez realizados, fotografía las hojas y guarda las imágenes dentro de `02-tarea-viernes-11/img/`, con nombres como `ejercicio01.jpg` o `ejercicio02-a.jpg`. Si utilizas otro formato, indica la extensión real del archivo.

Inserta cada imagen en el apartado Resolución del archivo Markdown correspondiente. Por ejemplo, en `docs/ejercicio01.md`:

```markdown
![Diagrama del ejercicio 1](../img/ejercicio01.jpg)
```

Las fotografías deberán seguir la nomenclatura `ejercicio01.jpg`, `ejercicio02.jpg`, etc. Si hay varias fotografías de un ejercicio, utiliza `ejercicio02-a.jpg`, `ejercicio02-b.jpg`, etc. Se admite PNG u otro formato de imagen compatible con GitHub, manteniendo el nombre base y la extensión real. No se aceptarán nombres genéricos como `foto.jpg`, `IMG_1234.jpg` o `captura.png`.

Las fotografías deben mostrar únicamente el trabajo correspondiente, estar correctamente orientadas y recortadas, ser legibles y mostrar el diagrama completo, sin elementos ajenos a la actividad. No basta con subirlas a la carpeta img: deben visualizarse desde el documento Markdown correspondiente. Las justificaciones y los ejercicios 5 y 8 se redactarán en Markdown. El código del ejercicio 7 se guardará en `src/ejercicio07/`.

Conserva los enunciados, las imágenes de partida y el código Java proporcionado. Completa tu nombre en este README.

## Seguimiento y entrega

Abre la carpeta clonada con Visual Studio Code. Registra los cambios conforme completes los ejercicios. Por ejemplo, desde la raíz del repositorio:

```bash
git status
git add 02-tarea-viernes-11/docs/ejercicio01.md 02-tarea-viernes-11/img/ejercicio01.jpg
git commit -m "Resolver ejercicio 1"
git push
```

Adapta los nombres de los archivos a los que hayas utilizado. No dejes todos los commits para el final de la clase. Los mensajes deben ser descriptivos y reflejar el trabajo realizado; evita mensajes como `cosas`, `aaa`, `cambios` o `prueba`.

Antes de entregar, comprueba que:

- [ ] El repositorio es privado y respeta exactamente la nomenclatura solicitada.
- [ ] La profesora está invitada como colaboradora.
- [ ] Mi nombre y apellidos figuran en el README de la actividad.
- [ ] He respetado la estructura de carpetas y archivos y conservado los enunciados.
- [ ] Las imágenes tienen los nombres indicados y no contienen elementos ajenos a la actividad.
- [ ] Los diagramas son legibles y las fotografías se visualizan desde los documentos Markdown.
- [ ] Los enlaces del índice funcionan.
- [ ] Los commits son descriptivos y reflejan el trabajo realizado durante la sesión.
- [ ] Todos los cambios están subidos a GitHub.

**No se aceptarán entregas que incumplan los requisitos obligatorios de nomenclatura, acceso, organización y formato establecidos en el enunciado.**

Entrega en Aules la URL de tu repositorio privado. Se revisará el trabajo realizado durante la sesión, la corrección de los diagramas, las justificaciones, la organización y la presentación académica del repositorio.

[Volver al índice de la unidad](../README.md)
