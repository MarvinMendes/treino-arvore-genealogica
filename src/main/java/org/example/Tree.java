package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Tree {

    private Node raiz;

    public void filhoDe(Node busca) {

        int nivel = 0;
        //outofmemoryerror
        Node[] familia = new Node[Integer.MAX_VALUE / 4];
        while (Objects.nonNull(busca)) {

            familia[nivel] = busca;
            busca = busca.getFolha();
            nivel = nivel + 1;
        }
        mostraNivelParental(nivel, familia);

    }

    private void mostraNivelParental(Integer nivel, Node... familia) {
        StringBuilder sb = new StringBuilder();
        List<Node> collect = Arrays.stream(familia)
                .filter(Objects::nonNull).collect(Collectors.toList());
        Node[] membrosFiltrados = collect.toArray(new Node[0]);

        String nome = familia[0].getNome();

        for (Integer i = 0; i < membrosFiltrados.length; i++) {
            var parentesco = "";
            var nomeParente = "";
            if(Objects.nonNull(membrosFiltrados[i].getFolha())) {
              nomeParente  = membrosFiltrados[i + 1].getNome();
            }

            switch (i) {
                case null -> parentesco = "Nada mais a mostrar";
                case 0 -> parentesco = "filho";
                case 1 -> parentesco = "neto";
                case 2 -> parentesco = "bisneto";
                default -> parentesco = validaPrefix(i).concat("neto");
            }

            System.out.println("*****************");
            sb.append(nome).append( " é ").append(parentesco.concat(" de ").concat(nomeParente));
            System.out.println(sb);
        }



    }

    private String validaPrefix(Integer i) {
        return i.toString().concat("°");
    }

    public Tree() {
    }

    public Tree(Node raiz) {
        this.raiz = raiz;
    }

    public Node getRaiz() {
        return raiz;
    }

    public void setRaiz(Node raiz) {
        this.raiz = raiz;
    }


    @Override

    public String toString() {
        return "Tree{" +
                "raiz=" + raiz +
                '}';
    }
}