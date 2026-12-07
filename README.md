# Agencia_Llanquihue_Tour_Semana_7

## Descripción
Proyecto en Java enfocado en el desarrollo orientado a objetos mediante polimorfismo y colecciones genéricas, extendiendo la jerarquía de servicios turísticos de la agencia. En esta versión se incorpora el método `mostrarInformacion()` sobrescrito (`@Override`) en cada subclase y se gestionan dinámicamente las instancias dentro de una lista polimórfica `List<ServicioTuristico>`, recorriéndolas mediante un bucle `for-each` sin depender de comprobaciones de tipo.

## Estructura
# `cl.duoc.llanquihuetour.model`
- `ServicioTuristico`: Superclase base con los atributos comunes, constructores, getters, setters y el método `mostrarInformacion()`.
- `RutaGastronomica`: Subclase que hereda de `ServicioTuristico`, incorpora sus atributos específicos y sobrescribe `mostrarInformacion()`.
- `PaseoLacustre`: Subclase que hereda de `ServicioTuristico`, incorpora sus atributos específicos y sobrescribe `mostrarInformacion()`.
- `ExcursionCultural`: Subclase que hereda de `ServicioTuristico`, incorpora sus atributos específicos y sobrescribe `mostrarInformacion()`.

# `cl.duoc.llanquihuetour.data`
- `GestorServicios`: Clase encargada de almacenar al menos cinco instancias de las distintas subclases en una colección genérica `List<ServicioTuristico>` y recorrerlas aplicando polimorfismo mediante `for-each`.

# `cl.duoc.llanquihuetour.ui`
- `Main`: Punto de entrada del programa para ejecutar el gestor y visualizar el catálogo de servicios turísticos por consola.

## Instrucciones de uso 
- Abre el proyecto en IntelliJ IDEA y ejecuta la clase `Main`.

## Autor
Ayline Fuentes.
