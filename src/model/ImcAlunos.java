package model;

import java.util.Scanner;

public class ImcAlunos {

    String nome;
    Double peso;
    Double altura;
    Double imc;


    public void obterDados() {

        Scanner leitor = new Scanner(System.in);



        System.out.print("Qual o nome do aluno? ");
        nome = leitor.nextLine();

        System.out.print("Qual o peso do aluno em KG? ");
        peso = leitor.nextDouble();

        System.out.print("Qual o peso do aluno METROS? ");
        altura = leitor.nextDouble();

        calcularImc();

    }

    public void calcularImc() {
        Scanner leitor = new Scanner(System.in);

        imc = peso / (altura * altura);

        exibirResultados();
    }

    public void exibirResultados() {

        System.out.println("---RESULTADO---");

        if (imc < 18.5){
            System.out.println("Aluno: "+nome);
            System.out.println ("IMC CALCULADO: " + imc);
            System.out.println("Status: abaixo do peso");

        } else if (imc >= 18.5 && imc < 25) {
            System.out.println("Aluno: "+nome);
            System.out.println ("IMC CALCULADO: " + imc);
            System.out.println("Status: Peso ideal (párabens)");

        } else if (imc >= 25 && imc < 30) {
            System.out.println("Aluno: "+nome);
            System.out.println ("IMC CALCULADO: " + imc);
            System.out.println("Status: Levemente acima do peso");

        } else if (imc >= 30 && imc < 35) {
            System.out.println("Aluno: "+nome);
            System.out.println ("IMC CALCULADO: " + imc);
            System.out.println("Status: Obesidade grau I");

        } else if (imc >= 35 && imc < 40) {
            System.out.println("Aluno: "+nome);
            System.out.println ("IMC CALCULADO: " + imc);
            System.out.println("Status: Obesidade grau II");

        }else {
            System.out.println("Aluno: "+nome);
            System.out.println ("IMC CALCULADO: " + imc);
            System.out.println("Status: Obesidade grau III (mórbida)");
        }

    }
}