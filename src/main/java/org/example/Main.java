package org.example;

import Expressoes.Soma;
import Expressoes.Subtracao;
import Interface.IExpression;
import NUmeros.Numero;

public class Main {
    public static void main(String[] args) {
        IExpression cinco = new Numero(5);
        IExpression tres = new Numero(3);
        IExpression dois = new Numero(2);

        IExpression soma = new Soma(cinco, tres);
        IExpression expression = new Subtracao(soma, dois);

            System.out.println(expression.interpretar());
        }
    }