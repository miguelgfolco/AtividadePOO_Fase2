interface Tributavel {
    double calcularImposto();
}

abstract class Produto {
    protected double preco;

    public Produto(double preco) {
        this.preco = preco;
    }

    public abstract double calcularPrecoFinal();
}

class ProdutoFisico extends Produto implements Tributavel {
    public ProdutoFisico(double preco) {
        super(preco);
    }

    public double calcularImposto() {
        return preco * 0.1;
    }

    public double calcularPrecoFinal() {
        return preco + 20 + calcularImposto();
    }
}

class ProdutoDigital extends Produto {
    public ProdutoDigital(double preco) {
        super(preco);
    }

    public double calcularPrecoFinal() {
        return preco;
    }
}

public class Marketplace {
    public static void main(String[] args) {
        Produto[] carrinho = {
            new ProdutoFisico(100),
            new ProdutoDigital(50)
        };

        double total = 0;

        for (Produto p : carrinho) {
            total += p.calcularPrecoFinal();
        }

        System.out.println("Total: " + total);
    }
}/*
Liskov:

ProdutoFisico e ProdutoDigital podem ser usados como Produto
no carrinho.

Ambos implementam calcularPrecoFinal corretamente,
sem alterar o comportamento esperado.
*/