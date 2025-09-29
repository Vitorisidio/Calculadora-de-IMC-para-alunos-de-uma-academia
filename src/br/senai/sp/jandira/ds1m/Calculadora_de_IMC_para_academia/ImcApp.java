package br.senai.sp.jandira.ds1m.Calculadora_de_IMC_para_academia;

import model.ImcAlunos;

public class ImcApp {

    public static void main(String[] args) {
        System.out.println("-------------------------");
        System.out.println("***CALCULADORA DE IMC***");
        System.out.println("-------------------------");;

    ImcAlunos imcAlunos = new ImcAlunos();
    imcAlunos.obterDados();

    }


}
