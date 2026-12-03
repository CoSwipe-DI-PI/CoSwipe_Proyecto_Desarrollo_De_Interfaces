package servicio;

import java.io.InputStream;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import modelo.Ejemplo;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

/**
 * Clase gestora de informes JasperReports.
 * Se encarga de cargar la plantilla (.jrxml), compilarla,
 * rellenarla con datos y exportar el resultado a PDF.
 *
 * @author Felipe Jimenez
 */
public class GestorInformes {

    /**
     * Genera un informe a partir de una plantilla y una lista de votos.
     *
     * @param plantilla  nombre del fichero .jrxml dentro de la carpeta /informes/
     * @param parametros valores de los parámetros $P{...} del informe (filtros, título...)
     * @param datos      lista de objetos Voto que se mostrarán en el informe
     * @return el informe relleno (JasperPrint), o null si se produce algún error
     */
    public JasperPrint generar(String plantilla, Map<String, Object> parametros, List<Ejemplo> datos) {
        // Variable de resultado: empieza en null y solo cambia si todo va bien
        JasperPrint jp = null;
        try {
            // Carga la plantilla con ruta relativa (dentro del proyecto, nunca C:\...)
            InputStream is = getClass().getResourceAsStream("/informes/" + plantilla);

            if (is == null) {
                // Si no encuentra el fichero, avisa al usuario
                JOptionPane.showMessageDialog(null, "No se encuentra la plantilla: " + plantilla,
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                // 1. Compila el .jrxml y lo convierte en un objeto JasperReport
                JasperReport jr = JasperCompileManager.compileReport(is);

                // 2. Rellena el informe: une plantilla + parámetros + datos.
                //    JRBeanCollectionDataSource convierte la lista de objetos en filas;
                //    cada getter del objeto (getTitulo...) se corresponde con un field del informe.
                jp = JasperFillManager.fillReport(jr, parametros, new JRBeanCollectionDataSource(datos));
            }
        } catch (JRException je) {
            // Error de JasperReports (plantilla mal hecha, field inexistente...)
            JOptionPane.showMessageDialog(null, "Error al generar el informe:\n" + je.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        return jp;
    }

    /**
     * Exporta un informe ya generado a un fichero PDF.
     *
     * @param jp      informe relleno devuelto por generar()
     * @param destino ruta del fichero PDF que se va a crear (por ejemplo "informe.pdf")
     */
    public void exportarPDF(JasperPrint jp, String destino) {
        // Solo exporta si el informe se generó correctamente
        if (jp != null) {
            try {
                // Crea el fichero PDF en la ruta indicada
                JasperExportManager.exportReportToPdfFile(jp, destino);
            } catch (JRException je) {
                // Error al escribir el PDF (ruta no válida, sin permisos...)
                JOptionPane.showMessageDialog(null, "Error al exportar a PDF:\n" + je.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}