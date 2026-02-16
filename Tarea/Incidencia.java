package Tareas.Tarea;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Incidencia {
    private int id;
    private String descripcion;
    private Date fechaRegistro;
    private String nivelPrioridad;

    public Incidencia(int id, String descripcion, String fechaStr, String nivelPrioridad)
        throws DescripcionInvalidaException, PrioridadInvalidaException, FechaInvalidaException {
        this.id = id;
        validarDescripcion(descripcion);
        validarPrioridad(nivelPrioridad);
        this.fechaRegistro = validarFecha(fechaStr);
        this.descripcion = descripcion.trim();
        this.nivelPrioridad = nivelPrioridad.trim().toUpperCase();

    }

    private void validarDescripcion(String descripcion) throws DescripcionInvalidaException {
        if (descripcion == null /* || descripcion.trim().isEmpty() */) {
            throw new DescripcionInvalidaException("La descripcion debe ser valida");
        }

        if (descripcion.trim().isEmpty()) {
            throw new DescripcionInvalidaException("La descripcion no debe estar vacia");
        }

        if (descripcion.trim().length() < 10) {
            throw new DescripcionInvalidaException("La descripcion debe tener al menos 10 caracteres");
        }
    }

    private void validarPrioridad(String prioridad) throws PrioridadInvalidaException {
        if (prioridad == null) {
            throw new PrioridadInvalidaException("La prioridad debe ser valida");
        }

        String p = prioridad.trim().toUpperCase();

        if (!(p.equals("ALTA") || p.equals("MEDIA") || p.equals("BAJA"))) {
            throw new PrioridadInvalidaException("La prioridad solo puede ser ALTA, MEDIA O BAJA");
        }
    }

    private Date validarFecha(String fechaStr) throws FechaInvalidaException {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        formato.setLenient(false);

        Date fecha;

        try {
            fecha = formato.parse(fechaStr);
        } catch (ParseException e) {
            throw new FechaInvalidaException("La fecha debe estar en esta formato: dd/MM/yyyy");
        }

        Date hoy = new Date();

        if (fecha.after(hoy)) {
            throw new FechaInvalidaException("La fecha debe ser actual");
        }

        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        return "ID: " + id +
                "\nDescripcion: " + descripcion +
                "\nFecha Registro: " + formato.format(fechaRegistro) +
                "\nNivel Prioridad: " + nivelPrioridad +
                "\n---------------------------------------";
    }
}
