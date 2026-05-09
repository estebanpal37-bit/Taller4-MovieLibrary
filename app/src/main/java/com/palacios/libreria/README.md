
#JESUS ESTEBAN PALACIOS REYES


## Reflexión

### ViewModel
El ViewModel se encarga de guardar los datos que necesita la pantalla.
Lo más útil es que cuando se rota el celular o Android recarga la app,
los datos no se pierden porque el ViewModel sigue vivo. En nuestra app
el MovieViewModel tiene la lista de películas y la película seleccionada.

### LiveData
LiveData avisa a la pantalla cuando algo cambió.
En vez de que la pantalla esté preguntando cada segundo si hay datos nuevos,
LiveData le avisa automáticamente cuando la lista de películas cambia.


### Repository
El Repository es el intermediario entre el ViewModel y la base de datos.
Esto hace que el código sea más ordenado y fácil de cambiar después.

### Navigation Component, NavController y Safe Args
Navigation Component es el sistema que maneja los cambios de pantalla en la app.
El NavController es el que ejecuta la navegación, es decir el que dice
"ve a esta pantalla". Safe Args permite pasar datos entre pantallas de forma
segura, por ejemplo cuando tocamos una película en la lista le pasamos el ID
al detalle sin riesgo de errores. Sin Safe Args se podía pasar el dato con
el nombre incorrecto y la app crasheaba.

### Room — Entity, DAO y Database
Room es la base de datos local de la app, guarda todo en el celular sin
necesidad de internet. Tiene tres partes: la Entity que representa una tabla,
en nuestro caso MovieEntity es la tabla de películas con sus columnas como
título, año y género. El DAO tiene los métodos para obtener, insertar,
actualizar y eliminar películas. Y la Database es la clase principal que
conecta todo y da acceso al DAO.


