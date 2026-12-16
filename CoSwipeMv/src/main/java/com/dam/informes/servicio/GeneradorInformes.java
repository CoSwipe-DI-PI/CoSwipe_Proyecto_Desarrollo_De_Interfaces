/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dam.informes.servicio;

/**
 *
 * @author Felipe Jimenez
 */
import java.io.InputStream;
import java.sql.Connection;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

public class GeneradorInformes {

    /**
     * Genera un JasperPrint compilando una plantilla .jrxml con una colección de JavaBeans.
     */
    public JasperPrint generarDesdeColeccion(String rutaJrxml,
                                             Map<String, Object> parametros,
                                             List<?> datos) throws JRException {
        InputStream flujoPlantilla = getClass().getResourceAsStream(rutaJrxml);
        if (flujoPlantilla == null) {
            throw new JRException("No se encontró la plantilla en el classpath: " + rutaJrxml);
        }
        JasperReport reporte = JasperCompileManager.compileReport(flujoPlantilla);
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(datos);
        return JasperFillManager.fillReport(reporte, parametros, dataSource);
    }

    /**
    * Genera un JasperPrint cargando un archivo .jasper precompilado y una conexión JDBC.
    */
    public JasperPrint generarDesdeBD(String rutaJasper,
                                      Map<String, Object> parametros,
                                      Connection conexion) throws JRException {
        InputStream flujoCompilado = getClass().getResourceAsStream(rutaJasper);
        if (flujoCompilado == null) {
            throw new JRException("No se encontró el archivo compilado: " + rutaJasper);
        }
        JasperReport reporte = (JasperReport) JRLoader.loadObject(flujoCompilado);
        return JasperFillManager.fillReport(reporte, parametros, conexion);
    }

    /**
     * Exporta un informe relleno directamente a un archivo PDF en disco.
     */
    public void exportarAPdf(JasperPrint informeLleno, String rutaDestinoPdf) throws JRException {
        JasperExportManager.exportReportToPdfFile(informeLleno, rutaDestinoPdf);
    }
}

