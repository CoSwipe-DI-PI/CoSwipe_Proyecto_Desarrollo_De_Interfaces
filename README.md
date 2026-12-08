![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Java Swing](https://img.shields.io/badge/GUI-Java_Swing-007396?style=for-the-badge&logo=java&logoColor=white)
GestorUsuarios : Sin GestorUsuarios, el registro todavía no estará conectado a la pantalla, pero no da error.
<pre>
CoSwipe/
├── build.xml
├── manifest.mf
├── nbproject/
├── Componentes/
│   └── Componentes.jar
├── lib/                          (jars de JasperReports)
└── src/
    ├── app/
    │   └── <b>Main.java</b>              ← M
    ├── modelo/                   
    │   ├── <b>Sala.java</b>             POJO
    │   ├── <b>Participante.java</b>     POJO
    │   ├── <b>Contenido.java</b>        POJO
    │   ├── <b>Voto.java</b>             POJO
    │   ├── <b>Usuario.java</b>          POJO
    │   ├── <b>ModeloApp.java</b>
    │   ├── <b>GestorUsuarios.java</b>
    │   ├── <b>PeliculaAPI.java</b>
    │   └── <b>VideojuegosAPI.java</b>
    ├── dao/
    │   ├── <b>SalaDAO.java</b>
    │   ├── <b>ParticipanteDAO.java</b>
    │   ├── <b>ContenidoDAO.java</b>
    │   ├── <b>VotoDAO.java</b>
    │   └── <b>UsuarioDAO.java</b>
    ├── servicio/
    │   └── <b>GestorInformes.java</b>
    ├── Vista/                    ← V
    │   ├── <b>VentanaRegistro.java</b>
    │   ├── <b>PantallaInicial.java + .form</b>
    │   ├── <b>PantallaCarga.java + .form</b>
    │   ├── <b>crearSalaPeliSerie.java + .form</b>
    │   ├── <b>crearSalaVideojuego.java + .form</b>
    │   ├── <b>MatchScreen.java+ .form</b>
    │   └── <b>CoSwipeMatchUI.java + .form</b>
    ├── control/                  ← C
    │   └── <b>ControlApp.java</b>
    ├── informes/
        └── votos.jrxml
    
</pre>
