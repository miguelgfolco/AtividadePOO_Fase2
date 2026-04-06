interface ConectavelIoT {
    void enviarDadosRede();
}

abstract class Sensor implements ConectavelIoT {
    protected double valor;

    public Sensor(double valor) {
        setValor(valor);
    }

    public void setValor(double valor) {
        if (!valorValido(valor)) {
            throw new IllegalArgumentException("Valor inválido");
        }
        this.valor = valor;
    }

    protected abstract boolean valorValido(double valor);
}

class SensorTemperatura extends Sensor {
    public SensorTemperatura(double valor) {
        super(valor);
    }

    protected boolean valorValido(double valor) {
        return valor >= -50 && valor <= 150;
    }

    public void enviarDadosRede() {
        System.out.println("Temperatura: " + valor);
    }
}

class SensorUmidade extends Sensor {
    public SensorUmidade(double valor) {
        super(valor);
    }

    protected boolean valorValido(double valor) {
        return valor >= 0 && valor <= 100;
    }

    public void enviarDadosRede() {
        System.out.println("Umidade: " + valor);
    }
}

class SensorPH extends Sensor {
    public SensorPH(double valor) {
        super(valor);
    }

    protected boolean valorValido(double valor) {
        return valor >= 0 && valor <= 14;
    }

    public void enviarDadosRede() {
        System.out.println("pH: " + valor);
    }
}

public class Sensores {
    public static void main(String[] args) {
        Sensor[] sensores = {
            new SensorTemperatura(25),
            new SensorUmidade(60),
            new SensorPH(7)
        };

        for (Sensor s : sensores) {
            s.enviarDadosRede();
        }
    }
}/*
Liskov:

Todos os tipos de Sensor (Temperatura, Umidade, PH)
podem substituir a classe Sensor no array.

O método enviarDadosRede() funciona corretamente para todos,
sem quebrar o sistema.
*/