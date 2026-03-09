Trabajo Practico 0
Ajustando nuestro IDE + Objetos Anémicos (a.k.a.: programación
procedural)
1. Cree una cuenta en Github (si aun no tiene). Cree su primer repositorio para comenzar a
   utilizarlo. Es posible utilizarlo desde el IDE o desde linea de comandos. Las acciones que
   utilizaremos en general son: git add, git commit y git push (este último sube los cambios locales a
   github).
2. Estudie en el IDE que utilice como formatear el código al guardar un archivo. Es decir, cada vez
   que grabemos los cambios los IDEs tienen la posibilidad de que formateen el código
   automáticamente. De esta forma, el formato es igual para todos los programadores.
3. Lea atentamente el siguiente artículo de Martin Fowler:
   https://www.martinfowler.com/bliki/AnemicDomainModel.html
   Luego, implemente una clase Tiempo y una clase Main (la cual instancia y utiliza la clase
   Tiempo), que impriman por consola (sysout), la fecha/hora de hoy en dos formatos diferentes:
   Largo, del tipo “Lunes 3 de Abril de 2020”. Y otro en formato corto del tipo: “03/04/2020”.
   Debe implementarlo de dos formas diferentes: 1) Anémica (según lo que entiendan del artículo) y
   no anémica (según lo que entiendan del artículo).
   En ambos casos deben explicar por que uno y el otro.

MODELO DE DOMINIO NO ANEMICO

En este modelo lo que se entiende que la logica la realiza el propio objeto siendo asi quien maneja su estado y comportamiento

Características:

Las clases del dominio contienen tanto los datos como la lógica relacionada con esos datos.

Los objetos son "inteligentes": manejan su propio estado y comportamiento.

Promueve la encapsulación y el polimorfismo, haciendo que el código sea más orientado a objetos.

La lógica de negocio está dentro de los métodos de la clase, no dispersa en otras partes.
En el código:

En Tiempo.java, los métodos FechaLarga() y FechaCorta() están dentro de la clase y usan el atributo fechaActual para realizar el formateo directamente.

En Main.java, solo se crea el objeto tiempo y se llaman los métodos: tiempo.FechaLarga(). El objeto se encarga de todo el procesamiento.

Ventajas: Mejor encapsulación, código más cohesivo y fácil de extender (por ejemplo, si quieres cambiar el formato, lo haces en Tiempo).

Desventajas: Puede hacer que las clases sean más grandes, pero en dominios complejos es preferible.

MODELO DE DOMINIO ANEMICO

Características:

Las clases del dominio (como Tiempo) actúan principalmente como contenedores de datos (estructuras de datos simples).

No contienen lógica de negocio; solo tienen getters y setters para acceder a los atributos.

La lógica se concentra en otras capas, como servicios o clases externas (en este caso, Main).

Es común en aplicaciones donde se prioriza la separación de responsabilidades, pero puede llevar a un código procedural dentro de clases que no son del dominio.

En el código:

En Tiempo.java, solo tienes un getter: FechaActual(), que devuelve la fecha sin procesarla.

En Main.java, toda la lógica de formateo (crear DateTimeFormatter, aplicar patrones) se hace fuera de la clase Tiempo. El objeto tiempo es solo un "saco de datos" que se usa para obtener la fecha, y luego Main maneja el resto.

Ventajas: Fácil de entender inicialmente, separa datos de lógica.
Desventajas: Viola el principio de encapsulación (la lógica debería estar en el objeto que maneja los datos). Puede hacer que el código sea menos orientado a objetos y más difícil de mantener si crece.

Diferencia entre modelo de dominio anémico y no anémico (o rico) se refiere a cómo se distribuye la lógica de negocio en el código orientado a objetos.

¿Cuál es mejor?

Depende del contexto. Para aplicaciones pequeñas o prototipos, el anémico puede ser suficiente. Para sistemas grandes y mantenibles, el no anémico es recomendado porque sigue mejor los principios SOLID (especialmente Single Responsibility y Encapsulation).
