package com.hospital.domain;

public class Paciente {
    private String nome;
    private String cpf;
    private Endereco endereco;
    private Medico medico;

    public Paciente() {
    }

    public Paciente(String nome, String cpf, Endereco endereco, Medico medico) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.medico = medico;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", endereco=" + endereco +
                ", medico=" + medico +
                '}';
    }
}
