package org.example.modelo;

public class Maestro extends PersonaUT implements Ensenador, Evaluador {
    private int noExpediente;
    private String puesto;
    private Double sueldo;

    public Maestro(){}

    public Maestro (int noExpediente, String nombre, String curp, String puesto, Double sueldo){
        super(nombre, curp);
        setNoExpediente(noExpediente);
        setPuesto(puesto);
        setSueldo(sueldo);
    }

    public int getNoExpediente() {
        return noExpediente;
    }

    public void setNoExpediente(int noExpediente) {
        if(noExpediente>2000000000 && noExpediente<2140000000){
            this.noExpediente = noExpediente;
        }
        else{
            System.out.println("Número de espediente no válido");
        }
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        if (puesto == null || puesto.trim().isEmpty()) {
            System.out.println("Error: El puesto es requerido");
        }
        else {
            this.puesto = puesto.toUpperCase();
        }
    }

    public Double getSueldo() {
        return sueldo;
    }

    public void setSueldo(Double sueldo) {
        if (sueldo != null && sueldo > 0) {
            this.sueldo = sueldo;
        }
        else {
            System.out.println("Error: El sueldo debe ser mayor a 0");
        }
    }

    @Override
    public String mostrarTipoPersona() {
        return "---- MAESTRO ----";
    }

    @Override
    public String toString() {
        return mostrarTipoPersona() + "\n" +
                "Número de Expediente: " + getNoExpediente() + "\n" +
                super.toString() +
                "Puesto: " + getPuesto() + "\n" +
                "Sueldo: $" + getSueldo() + "\n" +
                "----------------------------------------\n";
    }

    @Override
    public void ensenar() {
        System.out.println(getNombre() + " está enseñando.");
    }

    @Override
    public void evaluar() {
        System.out.println(getNombre() + " está evaluando.");
    }
}
