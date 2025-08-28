package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /* Desafio: Descubra a Árvore Genealógica da sua Família!
         * Você deseja descobrir o nome do seu tataravô, mas atualmente conhece apenas o nome do seu pai.
         *Seu pai, por sua vez, conhece o nome do pai dele, e assim sucessivamente.
         *Crie uma implementação que faça perguntas sucessivas a cada pessoa da família, até que não exista mais ninguém para informar.
         *
         * Requisitos:
         * Cada pessoa tem apenas um nome e sabe quem é seu pai.
         * Criar uma massa de teste para simular o cenário descrito.
         * Não utilizar estruturas de dados pré-existentes como List, ArrayList, etc.
         * O códido deve permitir informar qual nível hierárquico deseja obter.
         * Não deve ser lido nada do input do usuário, a massa de dados deve ser criada fixo.
         * A estrutura/algoritmo criado não deve ser fixo para, apenas o nível "tataravô" > "avô" > "pai" > "filho" > "neto".
         * Deve funcionar árvore maior ou menor, o algoritmo não é fixo somente a massa de dados.
         *
         * */

        Tree arvoreGenealogica = new Tree();
        Node avo = new Node(null, "Adao");
        Node pai = new Node(avo, "Caim");
        Node filho = new Node(pai, "Isaac");

        arvoreGenealogica.setRaiz(filho);
        arvoreGenealogica.filhoDe(filho);

    }
}