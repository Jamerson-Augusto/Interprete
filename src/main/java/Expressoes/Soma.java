package Expressoes;

import Interface.IExpression;

public class Soma implements IExpression {
   private IExpression esquerda;
   private IExpression direita;

    public Soma(IExpression esquerda, IExpression direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public int interpretar() {
        return this.esquerda.interpretar() + this.direita.interpretar();

    }
}
