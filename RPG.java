interface Curavel {
    void receberCura(int valor);
}

abstract class Heroi implements Curavel {
    protected int vida;

    public Heroi(int vida) {
        this.vida = vida;
    }

    public abstract void receberDano(int dano);
}

class Guerreiro extends Heroi {
    public Guerreiro(int vida) {
        super(vida);
    }

    public void receberDano(int dano) {
        vida -= (dano - 5);
    }

    public void receberCura(int valor) {
        vida += valor;
    }
}

class Mago extends Heroi {
    private int mana;

    public Mago(int vida, int mana) {
        super(vida);
        this.mana = mana;
    }

    public void receberDano(int dano) {
        if (mana >= 10) {
            mana -= 10;
        } else {
            vida -= dano;
        }
    }

    public void receberCura(int valor) {
        vida += valor;
        mana += valor / 2;
    }
}

public class RPG {
    public static void main(String[] args) {
        Heroi[] equipe = {
            new Guerreiro(100),
            new Mago(80, 50)
        };

        for (Heroi h : equipe) {
            h.receberDano(20);
        }
    }
}/*
Liskov:

Guerreiro e Mago podem ser usados como Heroi.

Ambos recebem dano e cura de formas diferentes,
mas sem quebrar o funcionamento do sistema.
*/