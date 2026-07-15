package org.example.modelo;

import java.util.Locale;

public class Alumno extends PersonaUt implements Enseñable, Evaluable {

    private int numExpediente;
    private String grupo;
    private double promedio;

    public Alumno() {
    }

    public Alumno(String nombre, String curp, int numExpediente,
                  String grupo, double promedio) {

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
            System.out.println("Número de expediente inválido");
        }
    }

    public String getGrupo() {
        if (grupo.isEmpty() || grupo.isBlank()) {
            System.out.println("El grupo es requerido");
            return "";
        } else {
            return grupo;
        }
    }

    public void setGrupo(String grupo) {
        if (!grupo.trim().isEmpty() && !grupo.isBlank()) {
            this.grupo = grupo;
        } else {
            System.out.println("El grupo es requerido");
        }
    }

    public double getPromedio() {

        String promedioFormato =
                String.format(Locale.US, "%.1f", this.promedio);

        return Double.parseDouble(promedioFormato);
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        } else {
            System.out.println("Promedio inválido");
        }
    }

    @Override
    public String mostrarTipoPersona() {
        return "Alumno";
    }

    @Override
    public String aprender() {
        return "El alumno está aprendiendo";
    }

    @Override
    public String recibirEvaluacion() {
        return "El alumno recibió una evaluación";
    }

    @Override
    public String toString() {
        return "Número de expediente: " + getNumExpediente() + "\n" +
                super.toString() + "\n" +
                "Grupo: " + getGrupo() + "\n" +
                "Promedio: " + getPromedio() + "\n" +
                "=====================================";
    }
}