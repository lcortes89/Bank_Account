package luisa.banco;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

class CuentaAhorrosTest {

    private static final double DELTA = 0.001d;

    @Test
    void cuentaInactivaSiSaldoMenorA10000() {
        CuentaAhorros c = new CuentaAhorros(5000f, 3f);
        assertThat(c.isActiva(), is(false));
    }

    @Test
    void cuentaActivaSiSaldoMayorOIgualA10000() {
        CuentaAhorros c = new CuentaAhorros(10000f, 3f);
        assertThat(c.isActiva(), is(true));
    }

    @Test
    void consignarNoHaceNadaSiInactiva() {
        CuentaAhorros c = new CuentaAhorros(5000f, 3f);
        c.consignar(1000f);
        assertThat((double) c.saldo, is(closeTo(5000d, DELTA)));
        assertThat(c.numConsignaciones, is(equalTo(0)));
    }

    @Test
    void consignarFuncionaSiActivaYPuedeActivarCuenta() {
        CuentaAhorros c = new CuentaAhorros(15000f, 3f);
        c.consignar(1000f);
        assertThat((double) c.saldo, is(closeTo(16000d, DELTA)));
        assertThat(c.numConsignaciones, is(equalTo(1)));
        assertThat(c.isActiva(), is(true));
    }

    @Test
    void retirarNoHaceNadaSiInactiva() {
        CuentaAhorros c = new CuentaAhorros(5000f, 3f);
        c.retirar(1000f);
        assertThat((double) c.saldo, is(closeTo(5000d, DELTA)));
        assertThat(c.numRetiros, is(equalTo(0)));
    }

    @Test
    void retirarFuncionaSiActivaYPuedeDesactivarCuenta() {
        CuentaAhorros c = new CuentaAhorros(15000f, 3f);
        c.retirar(6000f);
        assertThat((double) c.saldo, is(closeTo(9000d, DELTA)));
        assertThat(c.numRetiros, is(equalTo(1)));
        assertThat(c.isActiva(), is(false));
    }

    @Test
    void extractoMensualSinComisionSiRetirosMenoresOIgualA4() {
        CuentaAhorros c = new CuentaAhorros(50000f, 12f);
        c.retirar(1000f);
        c.retirar(1000f);
        c.extractoMensual();
        assertThat((double) c.comisionMensual, is(closeTo(0d, DELTA)));
    }

    @Test
    void extractoMensualConComisionPorRetirosAdicionales() {
        CuentaAhorros c = new CuentaAhorros(50000f, 12f);
        for (int i = 0; i < 6; i++) {
            c.retirar(100f);
        }
        c.extractoMensual();
        // 6 retiros, 2 adicionales -> comision = 2000
        assertThat((double) c.comisionMensual, is(closeTo(2000d, DELTA)));
    }

    @Test
    void imprimirRetornaSaldoComisionYTransacciones() {
        CuentaAhorros c = new CuentaAhorros(15000f, 3f);
        c.consignar(1000f);
        c.retirar(500f);
        String resultado = c.imprimir();
        assertThat(resultado, allOf(
                containsString("Saldo"),
                containsString("Comision mensual"),
                containsString("Transacciones: 2")
        ));
    }
}
