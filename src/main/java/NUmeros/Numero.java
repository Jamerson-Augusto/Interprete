package NUmeros;

import Interface.IExpression;

public class Numero implements IExpression {
   private int numero;

    public Numero(int numero) {
        this.numero = numero;
    }

    @Override
    public int interpretar() {
        return this.numero;

    }
}
