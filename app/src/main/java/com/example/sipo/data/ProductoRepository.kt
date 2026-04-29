package com.example.sipo.data

import com.example.sipo.R

object ProductoRepository {

    // Fotos propias: coloca PNG/WebP en app/src/main/res/drawable/ (nombre en minúsculas y guiones bajos)
    // y usa R.drawable.tu_archivo en imagenCatalogoResId de cada Producto.

    private fun textoBusqueda(
        titulo: String,
        p1: String,
        p2: String,
        intercambio: String,
        categoria: String,
        ubicacion: String
    ): String = listOf(titulo, p1, p2, intercambio, categoria, ubicacion).joinToString(" ")

    private val catalogo = listOf(
        Producto(
            id = "p_galaxy",
            titulo = "Samsung Galaxy S21",
            descripcion = textoBusqueda(
                "Samsung Galaxy S21",
                "Excelente estado, libre para cualquier operador, 128GB, kit completo.",
                "Compatible de fábrica, accesorios originales y batería en buen estado.",
                "Permuta o encime acordado",
                "Tecnología",
                "Bogotá"
            ),
            categoria = "Tecnología",
            ubicacion = "Bogotá",
            condicionIntercambio = "Permuta o encime acordado",
            valorEstimado = "$2.500.000",
            valoracion = 4.7f,
            esUsado = false,
            imagenCatalogoResId = R.drawable.catalog_img_phone,
            detalleParrafo1 = "Excelente estado, libre para cualquier operador, 128GB, kit completo.",
            detalleParrafo2 = "Compatible de fábrica, accesorios originales y batería en buen estado."
        ),
        Producto(
            id = "p_camara",
            titulo = "Cámara Réflex",
            descripcion = textoBusqueda(
                "Cámara Réflex",
                "Cuerpo y lente en muy buen estado; incluye bolso y trípode compacto.",
                "Ideal para retratos y viajes; sensor APS-C sin manchas en el sensor.",
                "Permuta directa o encime acordado",
                "Tecnología",
                "Bogotá"
            ),
            categoria = "Tecnología",
            ubicacion = "Bogotá",
            condicionIntercambio = "Permuta directa o encime acordado",
            valorEstimado = "$508.000",
            valoracion = 4.5f,
            esUsado = true,
            imagenCatalogoResId = R.drawable.catalog_img_camera,
            detalleParrafo1 = "Cuerpo y lente en muy buen estado; incluye bolso y trípode compacto.",
            detalleParrafo2 = "Ideal para retratos y viajes; sensor APS-C sin manchas en el sensor."
        ),
        Producto(
            id = "p_jackets",
            titulo = "Canala Jackets",
            descripcion = textoBusqueda(
                "Canala Jackets",
                "Chaqueta urbana talla M, costuras firmes y cierres revisados.",
                "Color azul marino; apta para clima frío de la sabana.",
                "Permuta o encime",
                "Moda",
                "Bogotá"
            ),
            categoria = "Moda",
            ubicacion = "Bogotá",
            condicionIntercambio = "Permuta o encime",
            valorEstimado = "$320.000",
            valoracion = 4.7f,
            esUsado = true,
            imagenCatalogoResId = R.drawable.catalog_img_jacket,
            detalleParrafo1 = "Chaqueta urbana talla M, costuras firmes y cierres revisados.",
            detalleParrafo2 = "Color azul marino; apta para clima frío de la sabana."
        ),
        Producto(
            id = "p1",
            titulo = "Bicicleta urbana",
            descripcion = textoBusqueda(
                "Bicicleta urbana",
                "Cuadro aluminio, frenos revisados hace un mes.",
                "Incluye candado en U y luces LED delanteras.",
                "Permuta directa o encime acordado",
                "Deportes",
                "Bogotá"
            ),
            categoria = "Deportes",
            ubicacion = "Bogotá",
            condicionIntercambio = "Permuta directa o encime acordado",
            valorEstimado = "$450.000",
            valoracion = 4.6f,
            esUsado = true,
            imagenCatalogoResId = R.drawable.catalog_img_bike,
            detalleParrafo1 = "Cuadro aluminio, frenos revisados hace un mes.",
            detalleParrafo2 = "Incluye candado en U y luces LED delanteras."
        ),
        Producto(
            id = "p2",
            titulo = "Consola retro",
            descripcion = textoBusqueda(
                "Consola retro",
                "Dos mandos originales y selección de cartuchos clásicos.",
                "Salida AV probada; carcasa sin grietas.",
                "Solo permuta",
                "Tecnología",
                "Medellín"
            ),
            categoria = "Tecnología",
            ubicacion = "Medellín",
            condicionIntercambio = "Solo permuta",
            valorEstimado = "$280.000",
            valoracion = 4.8f,
            esUsado = true,
            imagenCatalogoResId = R.drawable.catalog_img_console,
            detalleParrafo1 = "Dos mandos originales y selección de cartuchos clásicos.",
            detalleParrafo2 = "Salida AV probada; carcasa sin grietas."
        ),
        Producto(
            id = "p3",
            titulo = "Mesa de estudio",
            descripcion = textoBusqueda(
                "Mesa de estudio",
                "Mesa plegable con superficie laminada resistente a rayones.",
                "Dimensiones compactas para apartamentos pequeños.",
                "Permuta o encime por envío",
                "Hogar",
                "Cali"
            ),
            categoria = "Hogar",
            ubicacion = "Cali",
            condicionIntercambio = "Permuta o encime por envío",
            valorEstimado = "$120.000",
            valoracion = 4.3f,
            esUsado = true,
            imagenCatalogoResId = R.drawable.catalog_img_desk,
            detalleParrafo1 = "Mesa plegable con superficie laminada resistente a rayones.",
            detalleParrafo2 = "Dimensiones compactas para apartamentos pequeños."
        ),
        Producto(
            id = "p4",
            titulo = "Libros de programación",
            descripcion = textoBusqueda(
                "Libros de programación",
                "Tres volúmenes sobre Android, Kotlin y arquitectura limpia.",
                "Sin anotaciones a lápiz; cubiertas en buen estado.",
                "Permuta por otros libros técnicos",
                "Libros",
                "Bogotá"
            ),
            categoria = "Libros",
            ubicacion = "Bogotá",
            condicionIntercambio = "Permuta por otros libros técnicos",
            valorEstimado = "$90.000",
            valoracion = 4.9f,
            esUsado = false,
            imagenCatalogoResId = R.drawable.catalog_img_books,
            detalleParrafo1 = "Tres volúmenes sobre Android, Kotlin y arquitectura limpia.",
            detalleParrafo2 = "Sin anotaciones a lápiz; cubiertas en buen estado."
        )
    )

    fun todosLosProductos(): List<Producto> = catalogo

    fun obtenerPorId(id: String): Producto? = catalogo.find { it.id == id }
}
