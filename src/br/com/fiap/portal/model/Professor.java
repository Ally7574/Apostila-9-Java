package br.com.fiap.portal.model;

public class Professor extends Pessoa {
    private double salario;
    private boolean sm;

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public boolean isSm() {
        return sm;
    }

    public void setSm(boolean sm) {
        this.sm = sm;
    }
}
