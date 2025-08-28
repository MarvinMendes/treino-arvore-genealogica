package org.example;

public class Node {

    private Node folha;

    private String nome;

    public Node() {
    }

    public Node(Node folha, String nome) {
        this.folha = folha;
        this.nome = nome;
    }

    public Node getFolha() {
        return folha;
    }

    public void setFolha(Node folha) {
        this.folha = folha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Node retornaNoAnterior() {
        if(this.folha.getFolha() != null) {
            return folha.getFolha();
        }

        return new Node();

    }
    @Override
    public String toString() {
        return "Node{" +
                "folha=" + folha +
                ", nome='" + nome + '\'' +
                '}';
    }
}