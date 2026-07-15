package org.example.modelo;

public class Alumno extends PersonaUT implements Ensenable, Evaluable {
    private int numExpediente = 2025162050;
    private String grupo;
    private Double promedio;

    public Alumno() {
    }

    public Alumno(int numExpediente, String nombre, String curp, String grupo, Double promedio) {
        super(nombre, curp);
        setNumExpediente(numExpediente);
        setGrupo(grupo);
        setPromedio(promedio);
    }

    public int getNumExpediente() {

        return numExpediente;
    }

    public void setNumExpediente(int numExpediente) {
        if (numExpediente > 2000000000 && numExpediente < 2140000000) {
            this.numExpediente = numExpediente;
        } else {
            System.out.println("Número de expediente no vlido");
        }
    }

    public String getGrupo() {
        return grupo.toUpperCase();
    }

    public void setGrupo(String grupo) {
        if (grupo.isEmpty() || grupo.isBlank()) {
            System.out.println("El grupo es requerido");
        } else {
            this.grupo = grupo;
        }
    }

    public Double getPromedio() {
        String promedioFormato = String.format("%.1f", this.promedio);
        return Double.parseDouble((promedioFormato));
    }

    public void setPromedio(Double promedio) {
        if (promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        } else {
            System.out.println("El promedio debe ser entre 0 y 10");
        }

    }

    @Override
    public String mostrarTipoPersona() {
        return "---- ALUMNO ----";
    }

    @Override
    public String toString() {
        return mostrarTipoPersona() + "\n" +
                "Número de expediente: " + getNumExpediente() + "\n" +
                super.toString() +
                "Grupo: " + getGrupo() + "\n" +
                "Promedio: " + getPromedio() + "\n" +
                "-------------------------------------------------------\n";
    }

    @Override
    public void aprender() {
        System.out.println(getNombre() + " está aprendiendo.");
    }

    @Override
    public void recibirEvaluacion() {
        System.out.println(getNombre() + " recibió una evaluación.");
    }

}
