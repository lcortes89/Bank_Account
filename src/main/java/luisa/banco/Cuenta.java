package luisa.banco;

public class Cuenta {

    protected float saldo;
    protected int numConsignaciones = 0;
    protected int numRetiros = 0;
    protected float tasaAnual;
    protected float comisionMensual = 0;

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }

    public void consignar(float cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a consignar debe ser positiva");
        }
        this.saldo += cantidad;
        this.numConsignaciones++;
    }

    public void retirar(float cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a retirar debe ser positiva");
        }
        if (cantidad > this.saldo) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar el retiro");
        }
        this.saldo -= cantidad;
        this.numRetiros++;
    }

    public void calcularInteresMensual() {
        float interesMensual = this.saldo * (this.tasaAnual / 100f) / 12f;
        this.saldo += interesMensual;
    }

    public void extractoMensual() {
        this.saldo -= this.comisionMensual;
        calcularInteresMensual();
    }

    public String imprimir() {
        return "Saldo: " + this.saldo
                + ", Numero de consignaciones: " + this.numConsignaciones
                + ", Numero de retiros: " + this.numRetiros
                + ", Tasa anual: " + this.tasaAnual
                + ", Comision mensual: " + this.comisionMensual;
    }
}