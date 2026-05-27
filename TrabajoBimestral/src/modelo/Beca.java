package modelo;

import java.io.Serializable;

public class Beca implements Serializable {

    private static final long serialVersionUID = 1L;
    private String motivo;
    private double porcentajeDesc;

    public Beca(String motivo, double porcentajeDesc) {
        this.motivo = motivo;
        this.porcentajeDesc = porcentajeDesc;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public double getPorcentajeDesc() {
        return porcentajeDesc;
    }

    public void setPorcentajeDesc(double porcentajeDesc) {
        this.porcentajeDesc = porcentajeDesc;
    }
}