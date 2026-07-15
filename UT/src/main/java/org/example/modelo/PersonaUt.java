package org.example.modelo;

public abstract class PersonaUt {

    private String nombre;
    private String curp;

    public PersonaUt() {

    }

    public PersonaUt(String nombre, String curp) {
        setNombre(nombre);
        setCurp(curp);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("Dato inválido");
        }
    }

    public String getCurp() {

        if (curp == null) {
            return "";
        }

        return curp.toUpperCase();
    }

    public void setCurp(String curp) {
        if (curp != null && curp.trim().length() == 18 && !curp.isBlank()) {
            this.curp = curp;
        } else {
            System.out.println("CURP inválido");
        }
    }

    // Método abstracto
    public abstract String mostrarTipoPersona();

    @Override
    public String toString() {
        return "Nombre: " + getNombre() + "\n" +
                "Curp: " + getCurp() + "\n" +
                "Tipo de persona: " + mostrarTipoPersona();
    }
}