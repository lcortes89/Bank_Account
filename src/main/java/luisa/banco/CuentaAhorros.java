package luisa.banco;

public class CuentaAhorros extends Cuenta {

    protected boolean activa;

    public CuentaAhorros(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        actualizarEstado();
    }

    private void actualizarEstado() {
        this.activa = this.saldo >= 10000;
    }

    @Override
    public void consignar(float cantidad) {
        if (this.activa) {
            super.consignar(cantidad);
            actualizarEstado();
        }
    }

    @Override
    public void retirar(float cantidad) {
        if (this.activa) {
            super.retirar(cantidad);
            actualizarEstado();
        }
    }


    @Override
    public void extractoMensual() {
        if (this.numRetiros > 4) {
            int retirosAdicionales = this.numRetiros - 4;
            this.comisionMensual = retirosAdicionales * 1000f;
        }
        super.extractoMensual();
        actualizarEstado();
    }

    public boolean isActiva() {
        return this.activa;
    }

    @Override
    public String imprimir() {
        int transacciones = this.numConsignaciones + this.numRetiros;
        return "Saldo: " + this.saldo
                + ", Comision mensual: " + this.comisionMensual
                + ", Transacciones: " + transacciones;
    }
}