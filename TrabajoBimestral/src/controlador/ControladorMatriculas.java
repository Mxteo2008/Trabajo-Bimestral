package controlador;

import java.io.*;
import modelo.Beca;
import modelo.Estudiante;

public class ControladorMatriculas {

    private Estudiante[] listaEstudiantes;
    private int contadorEst;
    private double costoMatricula = 167.00;
    private String archivo = "datosMatriculas.dat";

    private static final String[] MESES = {
        "", "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    };

    public ControladorMatriculas() {
        listaEstudiantes = new Estudiante[100];
        contadorEst = 0;
        cargarArchivo();
    }

    public String matricular(String nombre, String nivel, double promedio,
            boolean tieneHermano, String cedula, int mesUltimoPago) {
        if (contadorEst >= listaEstudiantes.length) {
            return "Capacidad máx alcanzada";
        }

        // El estudiante calcula su propio atraso a partir del mes de último pago
        Estudiante nuevoAlumno = new Estudiante(nombre, nivel, cedula, mesUltimoPago);
        double descuentoAcumulado = 0.0;

        if (promedio >= 9.0) {
            nuevoAlumno.agregarBeca(new Beca("Beca por Mérito (Promedio: " + promedio + ")", 0.40));
            descuentoAcumulado += 0.50;
        }

        if (tieneHermano) {
            nuevoAlumno.agregarBeca(new Beca("Convenio Hermano", 0.20));
            descuentoAcumulado += 0.20;
        }

        if (descuentoAcumulado > 1.0) {
            descuentoAcumulado = 1.0;
        }

        listaEstudiantes[contadorEst] = nuevoAlumno;
        contadorEst++;
        guardarArchivo();

        double totalPagar = costoMatricula - (costoMatricula * descuentoAcumulado);

        int mesActual = 5;
        String estadoPago;
        if (mesUltimoPago >= mesActual) {
            estadoPago = " Al día con los pagos.";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Meses pendientes: ");
            for (int mes = mesUltimoPago + 1; mes <= mesActual; mes++) {
                sb.append(MESES[mes]);
                if (mes < mesActual) {
                    sb.append(", ");
                }
            }
            estadoPago = sb.toString();
        }

        return String.format(
                "Registro exitoso.\nEstudiante: %s | Nivel: %s\nTotal a pagar: $%.2f\n%s",
                nombre, nivel, totalPagar, estadoPago
        );
    }

    public String reporteAtraso() {
        StringBuilder texto = new StringBuilder();
        boolean hayMorosos = false;
        int mesActual = 5;

        for (int i = 0; i < contadorEst; i++) {
            Estudiante est = listaEstudiantes[i];
            int atraso = est.getMesAtraso();
            if (atraso > 2) {
                if (!hayMorosos) {
                    texto.append("--- Alertas: más de 2 meses de atraso ---\n\n");
                    hayMorosos = true;
                }
                int ultimoPagado = est.getMesUltimoPago();
                texto.append("-").append(est.getNombre())
                        .append(" (").append(atraso).append(" meses de atraso)\n");
                texto.append("  Pagado hasta: ").append(MESES[ultimoPagado]).append("\n");
                texto.append("  Meses que debe: ");
                for (int mes = ultimoPagado + 1; mes <= mesActual; mes++) {
                    texto.append(MESES[mes]);
                    if (mes < mesActual) {
                        texto.append(", ");
                    }
                }
                texto.append("\n\n");
            }
        }

        if (!hayMorosos) {
            return "No hay estudiantes con más de 2 meses de atraso.";
        }
        return texto.toString();
    }

    public String detalleAtrasosPorCedula(String cedulaBuscar) {
        int mesActual = java.time.LocalDate.now().getMonthValue();

        for (int i = 0; i < contadorEst; i++) {
            Estudiante est = listaEstudiantes[i];
            if (est.getCedula().equalsIgnoreCase(cedulaBuscar)) {
                int ultimoPagado = est.getMesUltimoPago();

                if (ultimoPagado >= mesActual) {
                    return "- " + est.getNombre() + " está al día con sus pagos.";
                }

                StringBuilder sb = new StringBuilder();
                sb.append("Estudiante: ").append(est.getNombre()).append("\n");
                sb.append("Cédula: ").append(est.getCedula()).append("\n");
                sb.append("Último mes pagado: ").append(MESES[ultimoPagado]).append("\n\n");
                sb.append("Meses pendientes de pago:\n");
                for (int mes = ultimoPagado + 1; mes <= mesActual; mes++) {
                    sb.append(" X ").append(MESES[mes]).append("\n");
                }
                sb.append("\nTotal meses en atraso: ").append(mesActual - ultimoPagado);
                return sb.toString();
            }
        }
        return "Estudiante no encontrado.";
    }

    public String historialBecas(String cedulaBuscar) {
        for (int i = 0; i < contadorEst; i++) {
            Estudiante actual = listaEstudiantes[i];
            if (actual.getCedula().equalsIgnoreCase(cedulaBuscar)) {
                String texto = "Historial de becas de " + actual.getNombre()
                        + " con cédula: " + actual.getCedula() + "\n";
                if (actual.getContadorBecas() == 0) {
                    return texto + "El alumno no tiene becas asignadas";
                }
                Beca[] becas = actual.getHistorialBecas();
                for (int j = 0; j < actual.getContadorBecas(); j++) {
                    Beca becaActual = becas[j];
                    double porcentaje = becaActual.getPorcentajeDesc() * 100;
                    texto = String.format("%s- %s\nDescuento: %.2f%%\n",
                            texto, becaActual.getMotivo(), porcentaje);
                }
                return texto;
            }
        }
        return "Estudiante no encontrado";
    }

    public String obtenerTodosLosEstudiantes() {
        if (contadorEst == 0) {
            return "No hay ningún estudiante matriculado en el sistema";
        }

        int mesActual = 5;

        StringBuilder texto = new StringBuilder("=== LISTA DE TODOS LOS MATRICULADOS ===\n");

        for (int i = 0; i < contadorEst; i++) {

            Estudiante est = listaEstudiantes[i];

            int ultimoPagado = est.getMesUltimoPago();

            String estadoPago;

            if (ultimoPagado >= mesActual) {
                estadoPago = "Al día ";
            } else {
                estadoPago = est.getMesAtraso() + " mes(es) de atraso";
            }

            String linea = String.format(
                    "- %s | Cédula: %s | Nivel: %s | Último pago: %s | %s\n",
                    est.getNombre(),
                    est.getCedula(),
                    est.getNivel(),
                    MESES[ultimoPagado],
                    estadoPago
            );

            texto.append(linea);
        }

        return texto.toString();
    }

    private void guardarArchivo() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(archivo))) {
            out.writeObject(listaEstudiantes);
            out.writeInt(contadorEst);
        } catch (Exception e) {
        }
    }

    private void cargarArchivo() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {
            listaEstudiantes = (Estudiante[]) in.readObject();
            contadorEst = in.readInt();
        } catch (Exception e) {
        }
    }
}
