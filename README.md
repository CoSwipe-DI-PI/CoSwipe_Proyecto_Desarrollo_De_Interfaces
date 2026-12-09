GestorUsuarios: sin GestorUsuarios, el registro todavía no estará conectado a la pantalla, pero no da error.

<pre>
CoSwipeMv/
├── <b>pom.xml</b>                           (dependencias: JasperReports…)
├── libs/
│   └── <b>Componentes.jar</b>
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       ├── dam/informes/servicio/
    │   │       │   └── <b>GeneradorInformes.java</b>    (clase del profesor)
    │   │       └── mycompany/coswipemv/
    │   │           ├── <b>CoSwipeMv.java</b>           ← Main
    │   │           ├── modelo/                  ← M
    │   │           │   ├── <b>Sala.java</b>              POJO
    │   │           │   ├── <b>Participante.java</b>      POJO
    │   │           │   ├── <b>Contenido.java</b>         POJO
    │   │           │   ├── <b>Voto.java</b>              POJO
    │   │           │   ├── <b>Usuario.java</b>           POJO
    │   │           │   ├── <b>ModeloApp.java</b>
    │   │           │   ├── <b>GestorUsuarios.java</b>
    │   │           │   ├── <b>PeliculaAPI.java</b>
    │   │           │   └── <b>VideojuegosAPI.java</b>
    │   │           ├── dao/
    │   │           │   ├── <b>SalaDAO.java</b>
    │   │           │   ├── <b>ParticipanteDAO.java</b>
    │   │           │   ├── <b>ContenidoDAO.java</b>
    │   │           │   ├── <b>VotoDAO.java</b>
    │   │           │   └── <b>UsuarioDAO.java</b>
    │   │           ├── servicio/
    │   │           │   └── <b>GestorInformes.java</b>
    │   │           ├── vista/                   ← V
    │   │           │   ├── <b>VentanaRegistro.java</b>
    │   │           │   ├── <b>PantallaInicial.java + .form</b>
    │   │           │   ├── <b>PantallaCarga.java + .form</b>
    │   │           │   ├── <b>crearSalaPeliSerie.java + .form</b>
    │   │           │   ├── <b>crearSalaVideojuego.java + .form</b>
    │   │           │   ├── <b>MatchScreen.java + .form</b>
    │   │           │   └── <b>CoSwipeMatchUI.java + .form</b>
    │   │           └── control/                 ← C
    │   │               └── <b>ControlApp.java</b>
    │   └── resources/
    │       ├── imagenes/
    │       │   └── logo.png
    │       └── informes/
    │           └── votos.jrxml
    └── test/
</pre>
