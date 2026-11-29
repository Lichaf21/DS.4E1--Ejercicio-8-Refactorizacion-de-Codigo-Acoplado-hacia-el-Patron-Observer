# DS.4E1--Ejercicio-8-Refactorizaci-n-de-C-digo-Acoplado-hacia-el-Patr-n-Observer

##  Explicacion y Razonamiento de la Solucion

Para resolver este ejercicio de refactorizacion de la aplicacion de gestion de proyectos, aplique el patron Observer con el objetivo de eliminar las dependencias directas entre la clase Tarea y los modulos de notificacion o estadisticas.

El razonamiento de la solucion fue el siguiente:

* La interfaz (ObservadorTarea): Define el contrato comun mediante el metodo actualizarEstado. Gracias a esto, la clase Tarea solo interactua con esta abstraccion sin conocer las clases concretas que reciben las actualizaciones.
* La interfaz (SujetoTarea): Declara las operaciones para suscribir, desvincular y notificar a los observadores.
* El Sujeto Concreto (Tarea): Conserva unicamente la responsabilidad de gestionar su propio estado (pendiente, en progreso, completada) y su lista de oyentes. Al invocar el metodo cambiarEstado, notifica de forma automatica a todos los observadores registrados.
* Los Observadores Concretos (ServicioNotificacionCorreo, ModuloEstadisticas y ModuloBitacoraProyectos): Implementan la interfaz ObservadorTarea para reaccionar ante los cambios de estado ejecutando sus tareas especificas de forma independiente.

De este modo se logra la inversion de control y se elimina el acoplamiento rigido, permitiendo agregar o modificar modulos oyentes sin alterar el codigo de la clase Tarea.

<img width="1297" height="740" alt="image" src="https://github.com/user-attachments/assets/616992d2-b325-403a-8bac-51d1f9c87690" />
