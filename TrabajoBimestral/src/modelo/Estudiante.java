package modelo;

import java.io.Serializable;

public class Estudiante implements Serializable {

    private static final long serialVersionUID = 1L;
    private String nombre;
    private String nivel;
    private String cedula;
    private int mesUltimoPago;
    private int mesAtraso;

    private Beca[] historialBecas;
    private int contadorBecas;

    public Estudiante(String nombre, String nivel, String cedula, int mesUltimoPago) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.cedula = cedula;
        this.mesUltimoPago = mesUltimoPago;
        int mesActual = 5;
        this.mesAtraso = Math.max(0, mesActual - mesUltimoPago);
        this.historialBecas = new Beca[2];
        this.contadorBecas = 0;
    }

    public void agregarBeca(Beca nuevaBeca) {
        if (contadorBecas < historialBecas.length) {
            historialBecas[contadorBecas] = nuevaBeca;
            contadorBecas++;
        }
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public int getMesUltimoPago() {
        return mesUltimoPago;
    }

    public void setMesUltimoPago(int mesUltimoPago) {
        this.mesUltimoPago = mesUltimoPago;
        int mesActual = java.time.LocalDate.now().getMonthValue();
        this.mesAtraso = Math.max(0, mesActual - mesUltimoPago);
    }

    public int getMesAtraso() {
        return mesAtraso;
    }

    public Beca[] getHistorialBecas() {
        return historialBecas;
    }

    public void setHistorialBecas(Beca[] historialBecas) {
        this.historialBecas = historialBecas;
    }

    public int getContadorBecas() {
        return contadorBecas;
    }

    public void setContadorBecas(int contadorBecas) {
        this.contadorBecas = contadorBecas;
    }
}