package com.dam.interfaces.informes;

import java.awt.Color;
import java.awt.FlowLayout;
import java.sql.Timestamp;
import java.util.GregorianCalendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

/**
 * Filtros de fechas y tipo para los informes (HU-2, HU-4, HU-5).
 * Cada plantilla llama distinto a sus parámetros, así que los nombres
 * ($P{DESDE}, $P{fechaInicio}...) y los valores del tipo se configuran
 * en Propiedades. Un nombre vacío significa "no enviar ese parámetro".
 *
 * @author Felipe Jimenez
 * @version 1.0
 */
public class PanelFiltroInforme extends JPanel {

    private final JLabel lblDesde = new JLabel("Desde:");
    private final JLabel lblHasta = new JLabel("Hasta:");
    private final JLabel lblTipo = new JLabel("Tipo:");
    private final JSpinner desde = crearSpinnerFecha(-30);
    private final JSpinner hasta = crearSpinnerFecha(0);
    private final JComboBox<String> tipo = new JComboBox<>();
    private final JLabel error = new JLabel(" ");
    private boolean mostrarFechas = true;
    private boolean mostrarTipo = true;

    // Nombres de los $P{} de la plantilla (por defecto, los de mis_matches)
    private String paramDesde = "DESDE";
    private String paramHasta = "HASTA";
    private String paramHastaExcl = "HASTA_EXCL";
    private String paramTipo = "TIPO";

    // Texto que ve el usuario y valor que se guarda en la BD, separados por comas
    private String textosTipo = "Todos,Películas y series,Videojuegos";
    private String valoresTipo = "Todos,Movies,Videogames";

    public PanelFiltroInforme() {
        setLayout(new FlowLayout(FlowLayout.LEFT, 8, 4));
        add(lblDesde);
        add(desde);
        add(lblHasta);
        add(hasta);
        add(lblTipo);
        add(tipo);
        error.setForeground(new Color(220, 38, 38));
        add(error);
        rellenarTipos();
    }

    /** Carga el desplegable con los textos de textosTipo. */
    private void rellenarTipos() {
        tipo.removeAllItems();
        String[] textos = textosTipo.split(",");
        for (int i = 0; i < textos.length; i++) {
            tipo.addItem(textos[i].trim());
        }
    }

    private static JSpinner crearSpinnerFecha(int diasDesdeHoy) {
        GregorianCalendar c = new GregorianCalendar();
        c.add(GregorianCalendar.DAY_OF_MONTH, diasDesdeHoy);
        JSpinner s = new JSpinner(new SpinnerDateModel(c.getTime(), null, null, GregorianCalendar.DAY_OF_MONTH));
        s.setEditor(new JSpinner.DateEditor(s, "dd/MM/yyyy"));
        return s;
    }

    /**
     * Comprueba el rango. Si "desde" es posterior a "hasta" muestra el error.
     * @return true si los filtros son válidos
     */
    public boolean validar() {
        if (mostrarFechas && getDesde().after(getHasta())) {
            error.setText("Revisa el rango de fechas");
            return false;
        }
        error.setText(" ");
        return true;
    }

    /**
     * Devuelve los $P{} con los nombres configurados.
     * "desde" es el día elegido a las 00:00, "hasta" el día elegido a las
     * 23:59:59.999 y "hastaExcl" el día siguiente a las 00:00.
     * Timestamp hereda de java.util.Date, así que vale para los dos tipos.
     *
     * @return mapa con los parámetros que espera la plantilla
     */
    public Map<String, Object> getParametros() {
        Map<String, Object> p = new HashMap<>();
        if (mostrarFechas) {
            GregorianCalendar c = new GregorianCalendar();
            c.setTime(inicioDia(getDesde()));
            poner(p, paramDesde, new Timestamp(c.getTimeInMillis()));
            c.setTime(inicioDia(getHasta()));
            c.add(GregorianCalendar.DAY_OF_MONTH, 1);
            poner(p, paramHastaExcl, new Timestamp(c.getTimeInMillis()));
            poner(p, paramHasta, new Timestamp(c.getTimeInMillis() - 1));
        }
        if (mostrarTipo) {
            poner(p, paramTipo, getValorTipo());
        }
        return p;
    }

    /** Solo añade el parámetro si tiene nombre. */
    private static void poner(Map<String, Object> p, String nombre, Object valor) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            p.put(nombre.trim(), valor);
        }
    }

    /** @return el valor de BD del tipo elegido, por ejemplo "Movies" */
    public String getValorTipo() {
        String[] valores = valoresTipo.split(",");
        int i = tipo.getSelectedIndex();
        if (i >= 0 && i < valores.length) {
            return valores[i].trim();
        }
        return getTipo();
    }

    private static Date inicioDia(Date d) {
        GregorianCalendar c = new GregorianCalendar();
        c.setTime(d);
        c.set(GregorianCalendar.HOUR_OF_DAY, 0);
        c.set(GregorianCalendar.MINUTE, 0);
        c.set(GregorianCalendar.SECOND, 0);
        c.set(GregorianCalendar.MILLISECOND, 0);
        return c.getTime();
    }

    public Date getDesde() {
        return (Date) desde.getValue();
    }

    public void setDesde(Date d) {
        desde.setValue(d);
    }

    public Date getHasta() {
        return (Date) hasta.getValue();
    }

    public void setHasta(Date d) {
        hasta.setValue(d);
    }

    public String getTipo() {
        return (String) tipo.getSelectedItem();
    }

    public void setTipo(String t) {
        tipo.setSelectedItem(t);
    }

    public String getParamDesde() {
        return paramDesde;
    }

    public void setParamDesde(String s) {
        paramDesde = s;
    }

    public String getParamHasta() {
        return paramHasta;
    }

    public void setParamHasta(String s) {
        paramHasta = s;
    }

    public String getParamHastaExcl() {
        return paramHastaExcl;
    }

    public void setParamHastaExcl(String s) {
        paramHastaExcl = s;
    }

    public String getParamTipo() {
        return paramTipo;
    }

    public void setParamTipo(String s) {
        paramTipo = s;
    }

    public String getTextosTipo() {
        return textosTipo;
    }

    public void setTextosTipo(String s) {
        textosTipo = s;
        rellenarTipos();
    }

    public String getValoresTipo() {
        return valoresTipo;
    }

    public void setValoresTipo(String s) {
        valoresTipo = s;
    }

    public boolean isMostrarFechas() {
        return mostrarFechas;
    }

    public void setMostrarFechas(boolean b) {
        mostrarFechas = b;
        lblDesde.setVisible(b);
        desde.setVisible(b);
        lblHasta.setVisible(b);
        hasta.setVisible(b);
    }

    public boolean isMostrarTipo() {
        return mostrarTipo;
    }

    public void setMostrarTipo(boolean b) {
        mostrarTipo = b;
        lblTipo.setVisible(b);
        tipo.setVisible(b);
    }
}