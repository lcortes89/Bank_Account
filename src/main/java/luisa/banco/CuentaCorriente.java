package luisa.banco;

public class CuentaCorriente extends Cuenta {

    protected float sobregiro = 0;

    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
    }

    @Override
    public void retirar(float cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a retirar debe ser positiva");
        }
        if (cantidad > this.saldo) {
            this.sobregiro += (cantidad - this.saldo);
            this.saldo = 0;
        } else {
            this.saldo -= cantidad;
        }
        this.numRetiros++;
    }

    @Override
    public void consignar(float cantidad) {
        super.consignar(cantidad);
        if (this.sobregiro > 0) {
            if (this.saldo >= this.sobregiro) {
                this.saldo -= this.sobregiro;
                this.sobregiro = 0;
            } else {
                this.sobregiro -= this.saldo;
                this.saldo = 0;
            }
        }
    }

    @Override
    public void extractoMensual() {
        super.extractoMensual();
    }

    public float getSobregiro() {
        return this.sobregiro;
    }

    @Override
    public String imprimir() {
        int transacciones = this.numConsignaciones + this.numRetiros;
        return "Saldo: " + this.saldo
                + ", Comision mensual: " + this.comisionMensual
                + ", Transacciones: " + transacciones
                + ", Sobregiro: " + this.sobregiro;
    }
}