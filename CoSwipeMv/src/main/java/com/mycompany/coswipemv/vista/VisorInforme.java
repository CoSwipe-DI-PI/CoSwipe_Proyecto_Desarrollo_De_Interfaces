package com.mycompany.coswipemv.vista;

import java.awt.BorderLayout;
import java.awt.Window;
import javax.swing.JDialog;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.swing.JRViewer;

/**
 * Ventana donde se ve un informe ya generado (apartado 4.5 del documento).
 *
 * JDialog es la clase de Swing para ventanas secundarias o cuadros de
 * diálogo que dependen de una ventana principal (la "padre").
 * @author Felipe Jimenez
 */
public class VisorInforme extends JDialog {

    /**
     * @param padre   ventana desde la que se abre el informe (se centra encima de ella)
     * @param titulo  texto de la barra de título, por ejemplo "Resumen de la sala"
     * @param informe el informe ya relleno con datos (lo devuelve GeneradorInformes)
     */
    public VisorInforme(Window padre, String titulo, JasperPrint informe) {
        // APPLICATION_MODAL: mientras el visor está abierto no se puede
        // usar el resto de la app; hay que cerrarlo primero.
        super(padre, titulo, ModalityType.APPLICATION_MODAL);

        // Al pulsar la X se cierra SOLO este diálogo y se libera su memoria.
        // (Con EXIT_ON_CLOSE se cerraría toda la aplicación.)
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // BorderLayout divide la ventana en norte, sur, este, oeste y centro.
        // Lo que va en el CENTRO ocupa todo el espacio libre.
        setLayout(new BorderLayout());

        // JRViewer es un JPanel que trae JasperReports. Recibe el JasperPrint
        // (el informe ya relleno) y lo dibuja con su propia barra de botones:
        //   - Guardar/exportar a PDF, Excel (XLSX), Word, HTML, CSV...
        //   - Imprimir
        //   - Primera / anterior / siguiente / última página
        //   - Zoom (acercar, alejar, ajustar a página o a ancho)
        // Por eso no hay que programar esos botones: los da Jasper.
        // Se pone en el CENTRO para que el informe ocupe toda la ventana.
        add(new JRViewer(informe), BorderLayout.CENTER);

        // Tamaño inicial del visor en píxeles (ancho x alto).
        setSize(900, 700);

        // Centra el visor encima de la ventana padre.
        setLocationRelativeTo(padre);
    }
}