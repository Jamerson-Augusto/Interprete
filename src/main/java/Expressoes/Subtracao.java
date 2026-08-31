package Expressoes;

import Interface.IExpression;

public class Subtracao implements IExpression {
   private IExpression esquerda;
   private IExpression direita;

    public Subtracao(IExpression esquerda, IExpression direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public int interpretar() {
        return this.esquerda.interpretar() - this.direita.interpretar();
    }
}
