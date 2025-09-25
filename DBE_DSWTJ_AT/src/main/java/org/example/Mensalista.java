package org.example;

public class Mensalista {
    int matricula;
    String nome;
    
    boolean deleted = false;

    public Mensalista() {}

    public Mensalista(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isDeleted() {
        return deleted;
    }
}
