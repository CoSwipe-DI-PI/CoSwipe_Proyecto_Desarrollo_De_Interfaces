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
│       └── maven-metadata-local.xml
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
    │           ├── ficha_titulo.jrxml
    │           ├── matches_genero_plataforma.jrxml
    │           ├── mis_matches.jrxml
    │           ├── panel_actividad_v2.jrxml
    │           └── resumen_sala.jrxml
    └── test/
</pre>
