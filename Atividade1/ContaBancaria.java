public class ContaBancaria extends Thread {
    private int saldo;

    public ContaBancaria (int saldo) {
        this.saldo = saldo;
    }

    public int depositar (int valor) {
        this.saldo += valor;
        return this.saldo;
    }

    public int sacar (int valor) {
        this.saldo -= valor;
        return this.saldo;
    }

    public int getSaldo() {
        return this.saldo;
    }

}
