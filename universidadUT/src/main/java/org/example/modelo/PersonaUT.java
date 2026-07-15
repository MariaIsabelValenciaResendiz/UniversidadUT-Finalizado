package org.example.modelo;

public abstract class PersonaUT {

    private String nombre;
    private String curp;

    public PersonaUT() {
    }

    public PersonaUT(String nombre, String curp) {
        setNombre(nombre);
        setCurp(curp);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("Error: el nombre es requerido");
        } else {
            this.nombre = nombre.toUpperCase();
        }
    }

    public String getCurp() {
        return curp;
    }

    public void setCurp(String curp) {
        if (curp == null || curp.trim().isEmpty()) {
            System.out.println("Error: la CURP es requerida");
        } else {
            this.curp = curp.toUpperCase();
        }
    }

    public abstract String mostrarTipoPersona();

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\n" +
                "CURP: " + curp + "\n";
    }
}