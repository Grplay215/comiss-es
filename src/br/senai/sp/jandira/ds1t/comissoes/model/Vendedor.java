package br.senai.sp.jandira.ds1t.comissoes.model;

import java.util.Scanner;

public class Vendedor {

    String nomeDoVendedor;
    double totalDasVendas;
    double percentualDaComissao;
    double valordaComissao;


    public void obterDados(){
        Scanner leitor = new Scanner(System.in);

        // adquirindo os dados dos vendedores
        System.out.println("** CALCULADORA DE COMISSÕES**");
        System.out.println("-----------------------------------");

        //obtendo o nome do vendedor
        System.out.print("Nome do Vendedor(a): ");
        nomeDoVendedor = leitor.nextLine();

        //obtendo o total de vendas
        System.out.print("total de vendas do(a) " +nomeDoVendedor+ ": " );
        totalDasVendas = leitor.nextDouble();

        calcularComissao();
    }

    public void calcularComissao(){
        if(totalDasVendas < 20000 ){
            percentualDaComissao = 5;
        }  else {
            percentualDaComissao = 10;
        }

        valordaComissao = totalDasVendas * percentualDaComissao / 100;

        System.out.println(valordaComissao);

    }

    public void exibirDador(){

        System.out.println("--------------------------------------");
        System.out.println("NOME DO VENDEDOR :" +nomeDoVendedor+ " " );
        System.out.println("TOTAL DE VENDAS :" +totalDasVendas+ " ");
        System.out.println("PERCENTUAL DAS COMISSÃO :" +percentualDaComissao+ " ");
        System.out.println("VALOR DA COMISSÃO :" +valordaComissao+ " ");
        System.out.println("--------------------------------------");
    }

}
