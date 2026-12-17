<pre>
CoSwipeMv/
├── pom.xml
├── libs/
│   └── <b>Componentes.jar</b>                     ← Componentes.jar original
├── libs-repo/                              ← Copia Componentes.jar para Maven
│   └── com/coswipe/Componentes/
│       ├── 1.0.0/
│       │   ├── <b>Componentes-1.0.0.jar</b>
│       │   └── Componentes-1.0.0.pom
│       └── maven-metadata.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       ├── dam/informes/servicio/
    │   │       │   └── <b>GeneradorInformes.java</b>
    │   │       └── mycompany/coswipemv/
    │   │           ├── <b>CoSwipeMv.java</b>              ← Main
    │   │           ├── control/                    ← C
    │   │           │   └── <b>ControlApp.java</b>
    │   │           ├── modelo/                     ← M
    │   │           │   ├── <b>ModeloApp.java</b>
    │   │           │   ├── <b>PeliculaAPI.java</b>
    │   │           │   ├── <b>Usuario.java</b>      ← clase vacia (id,nick,admin)?
    │   │           │   └── <b>VideojuegosAPI.java</b>
    │   │           └── vista/                      ← V
    │   │               ├── <b>CoSwipeMatchUI.java</b>
    │   │               ├── <b>MatchScreen.java</b>
    │   │               ├── <b>PantallaCarga.java</b>
    │   │               ├── <b>PantallaInicial.java</b>
    │   │               ├── <b>crearSalaPeliSerie.java</b>
    │   │               └── <b>crearSalaVideojuego.java</b>
    │   └── resources/
    │       ├── imagenes/
    │       │   └── Logo.png
    │       └── informes/                           ← Plantillas Jasper
    │           ├── <b>ficha_titulo.jrxml</b>
    │           ├── <b>matches_genero_plataforma.jrxml</b>
    │           ├── <b>mis_matches.jrxml</b>
    │           ├── <b>panel_actividad_v2.jrxml</b>
    │           └── <b>resumen_sala.jrxml</b>
    └── test/
</pre>
