# ProyectoFinal_RinconGamer_Mario_Fernando_Manuel_Mohammed
Autores: Mario - Manuel - Fernando - Mohammed
En este repositorio se encuentra la aplicación de Android Studio y es el repositorio principal del proyecto final, donde solamente pondremos los componentes esenciales de la aplicación.

Actualmente, contamos con un prototipo avanzado desarrollado en local, que ya incorpora las primeras ventanas principales de la aplicación, las cuales se detallarán a continuación.

Para completar el proyecto, únicamente queda implementar las dos ventanas restantes, cuya funcionalidad depende de la integración de **Supabase**. Esta herramienta es imprescindible para que ambas ventanas puedan mostrar y gestionar correctamente la información, ya que, sin dicha conexión, aparecerían vacías al no disponer de los datos necesarios.

**Directorio Draw:**
En este archivo se han puesto los diferentes recursos visuales de la aplicación, incluyendo la paleta de colores, efectos degradados y logotipos. El objetivo es mejorar la apariencia estética de la interfaz, aportando una mayor coherencia visual y haciendo que la aplicación resulte más atractiva para el usuario.

**juegos.json:** 
Este archivo se encuentra almacenado en la carpeta `assets` y permite guardar y gestionar localmente los datos relacionados con los juegos. Lo que permite que de cara al desarrollo final de la aplicación, será necesario migrar esta información a **Supabase**, con el objetivo de centralizar los datos en una base de datos y permitir su consulta y gestión de forma dinámica.

**activity_main:**
En esta ventana se ha desarrollado la interfaz visual de inicio de sesión (*Login*) de la aplicación, replicando fielmente el diseño establecido en Figma. Además, cuenta con la funcionalidad correspondiente, implementada en el archivo `MainActivity.java`, donde se gestiona la lógica asociada al inicio de sesión (*Todo esta en local*).

**ajuste.xml:**
En esta ventana se ha desarrollado el apartado de configuración del perfil de usuario. Desde aquí, el usuario puede modificar su nombre de usuario, cambiar su foto de perfil y cerrar sesión. Su objetivo es ofrecer una interfaz sencilla para gestionar los ajustes básicos de la cuenta.

**coleccion_activity.xml:**
En esta ventana se ha desarrollado el apartado de colección personal del usuario, donde puede almacenar y gestionar sus propios juegos mediante un `RecyclerView`. Además, tiene un sistema de filtrado que permite organizar los juegos según su estado: *Jugando*, *Completado* o *Pendiente*.
La ventana cuenta también con su correspondiente funcionalidad (*Todo esta en local*).
