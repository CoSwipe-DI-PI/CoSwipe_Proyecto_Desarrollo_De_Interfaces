<pre>
CoSwipeMv/
├── pom.xml                                 ← dependencias Componentes + ComponentesInformes
├── libs/
│   ├── <b>Componentes.jar</b>                     ← Componentes.jar original
│   └── <b>ComponentesInformes-1.0.jar</b>         ← ComponentesInformes.jar original
├── libs-repo/                              ← Copia de los jar con estructura Maven
│   └── com/coswipe/
│       ├── Componentes/
│       │   ├── 1.0.0/
│       │   │   ├── <b>Componentes-1.0.0.jar</b>
│       │   │   └── Componentes-1.0.0.pom
│       │   └── maven-metadata.xml
│       └── ComponentesInformes/            
│           └── 1.0.0/
│               ├── <b>ComponentesInformes-1.0.0.jar</b>
│               └── ComponentesInformes-1.0.0.pom
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       ├── dam/informes/servicio/
    │   │       │   └── <b>GeneradorInformes.java</b>       ← Clase del profesor (compila, rellena, exporta)
    │   │       └── mycompany/coswipemv/
    │   │           ├── <b>CoSwipeMv.java</b>              ← Main
    │   │           ├── control/                    ← C
    │   │           │   └── <b>ControlApp.java</b>          ← crea GestorUsuarios y da el rol a los botones
    │   │           ├── modelo/                     ← M
    │   │           │   ├── <b>ModeloApp.java</b>
    │   │           │   ├── <b>PeliculaAPI.java</b>
    │   │           │   ├── <b>Usuario.java</b>             ← clase vacia (id, nick y admin)?
    │   │           │   ├── <b>GestorUsuarios.java</b>      ← sesión: usuario actual, invitado, anfitrión, admin
    │   │           │   └── <b>VideojuegosAPI.java</b>
    │   │           └── vista/                      ← V
    │   │               ├── <b>CoSwipeMatchUI.java</b>
    │   │               ├── <b>MatchScreen.java</b>
    │   │               ├── <b>PantallaCarga.java</b>
    │   │               ├── <b>PantallaInicial.java</b>
    │   │               ├── <b>VisorInforme.java</b>        ← JDialog con JRViewer
    │   │               ├── <b>crearSalaPeliSerie.java</b>
    │   │               └── <b>crearSalaVideojuego.java</b>
    │   └── resources/
    │       ├── imagenes/
    │       │   └── Logo.png
    │       └── informes/                           
    │           ├── <b>ficha_titulo.jrxml</b>               ← HU-3
    │           ├── <b>matches_genero_plataforma.jrxml</b>  ← HU-4
    │           ├── <b>mis_matches.jrxml</b>                ← HU-2
    │           ├── <b>panel_actividad_v2.jrxml</b>         ← HU-5
    │           └── <b>resumen_sala.jrxml</b>               ← HU-1
    └── test/
</pre>
