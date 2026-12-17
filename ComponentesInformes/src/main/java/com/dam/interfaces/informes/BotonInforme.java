package com.dam.interfaces.informes;

import java.awt.Color;
import java.awt.Cursor;
import java.beans.Beans;
import javax.swing.JButton;

/**
 * Botón reutilizable para lanzar un informe. No genera el informe: solo guarda
 * su configuración (plantilla, rol, estado) y el controlador hace el resto.
 *
 * @author Felipe Jimenez
 * @version 1.0
 * 
 */
public class BotonInforme extends JButton {

    /** Violeta eléctrico #8F00FF. */
    public static final Color VIOLETA = new Color(0x8F, 0x00, 0xFF);

    private String rutaJrxml = "";
    private Rol rolRequerido = Rol.TODOS;
    private boolean ocultarSinPermiso = true;
    private String mensajeSinPermiso = "No tienes permiso para este informe";
    private boolean registrado;
    private boolean anfitrion;
    private boolean admin;
    private boolean cargando;
    private String textoNormal;

    /** Constructor vacío (obligatorio para la paleta de NetBeans). */
    public BotonInforme() {
        this("Ver informe");
    }

    /** @param texto texto del botón, por ejemplo "Ver resumen" */
    public BotonInforme(String texto) {
        super(texto);
        setBackground(VIOLETA);
        setForeground(Color.WHITE);
        setOpaque(true);              // para que el color se pinte en todos los Look&Feel
        setContentAreaFilled(true);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        aplicarPermisos();
    }

    /** @return true si el usuario actual cumple el rol requerido */
    public boolean tienePermiso() {
        switch (rolRequerido) {
            case REGISTRADO:
                return registrado;
            case ANFITRION:
                return anfitrion;
            case ADMIN:
                return admin;
            default:
                return true;
        }
    }

    /** Oculta o deshabilita el botón según el rol del usuario actual. */
    private void aplicarPermisos() {
        // En el diseñador de NetBeans nadie ha iniciado sesión:
        // el botón se enseña siempre para poder verlo y colocarlo.
        if (Beans.isDesignTime()) {
            setVisible(true);
            return;
        }

        boolean ok = tienePermiso();

        if (ocultarSinPermiso) {
            setVisible(ok);
            // setToolTipText pone el texto de ayuda que sale al dejar
            // el ratón encima del botón. null = sin ayuda.
            setToolTipText(null);
        } else {
            setVisible(true);
            if (ok) {
                setToolTipText(null);
            } else {
                // Explica al usuario por qué el botón está deshabilitado,
                // por ejemplo "Regístrate para guardar tu historial".
                setToolTipText(mensajeSinPermiso);
            }
        }

        super.setEnabled(ok && !cargando);
    }

    /** Evita que alguien lo habilite por fuera sin permiso. */
    @Override
    public void setEnabled(boolean activo) {
        super.setEnabled(activo && tienePermiso() && !cargando);
    }

    public String getRutaJrxml() {
        return rutaJrxml;
    }

    public void setRutaJrxml(String rutaJrxml) {
        this.rutaJrxml = rutaJrxml;
    }

    public Rol getRolRequerido() {
        return rolRequerido;
    }

    public void setRolRequerido(Rol rol) {
        this.rolRequerido = rol;
        aplicarPermisos();
    }

    public boolean isOcultarSinPermiso() {
        return ocultarSinPermiso;
    }

    public void setOcultarSinPermiso(boolean b) {
        this.ocultarSinPermiso = b;
        aplicarPermisos();
    }

    public String getMensajeSinPermiso() {
        return mensajeSinPermiso;
    }

    public void setMensajeSinPermiso(String m) {
        this.mensajeSinPermiso = m;
        aplicarPermisos();
    }

    public boolean isRegistrado() {
        return registrado;
    }

    public void setRegistrado(boolean b) {
        this.registrado = b;
        aplicarPermisos();
    }

    public boolean isAnfitrion() {
        return anfitrion;
    }

    public void setAnfitrion(boolean b) {
        this.anfitrion = b;
        aplicarPermisos();
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean b) {
        this.admin = b;
        aplicarPermisos();
    }

    public boolean isCargando() {
        return cargando;
    }

    /**
     * Activa o quita el estado "Generando…". Avisa con un PropertyChange
     * "cargando" para que la ventana pueda enseñar una barra de progreso.
     */
    public void setCargando(boolean nuevo) {
        boolean viejo = this.cargando;
        if (nuevo && !viejo) {
            textoNormal = getText();
            setText("Generando…");
        } else if (!nuevo && viejo) {
            setText(textoNormal);
        }
        this.cargando = nuevo;
        aplicarPermisos();
        firePropertyChange("cargando", viejo, nuevo);
    }
}