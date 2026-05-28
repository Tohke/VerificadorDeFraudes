package com.parallel;

public class Transacao {

    private String id;
    private double valor;
    private String status;
    private String cpfCliente;

    public Transacao(String id, double valor, String cpfCliente) {
        this.id = id;
        this.valor = valor;
        this.status = "PROCESSANDO";
        this.cpfCliente = cpfCliente;
    }

    public String getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public String getStatus() {
        return status;
    }

    public String getCpfCliente() {
        return cpfCliente;
    }
}
