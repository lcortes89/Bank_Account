package luisa.banco;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CuentaCorrienteTest {

    private static final double DELTA = 0.001d;

    @Test
    void constructorInicializaSobregiroEnCero() {
        CuentaCorriente c = new CuentaCorriente(10000f, 5f);
        assertThat((double) c.getSobregiro(), is(closeTo(0d, DELTA)));
    }

    @Test
    void retirarDentroDelSaldoNoGeneraSobregiro() {
        CuentaCorriente c = new CuentaCorriente(10000f, 5f);
        c.retirar(4000f);
        assertThat((double) c.saldo, is(closeTo(6000d, DELTA)));
        assertThat((double) c.getSobregiro(), is(closeTo(0d, DELTA)));
        assertThat(c.numRetiros, is(equalTo(1)));
    }

    @Test
    void retirarMasDelSaldoGeneraSobregiro() {
        CuentaCorriente c = new CuentaCorriente(10000f, 5f);
        c.retirar(15000f);
        assertThat((double) c.saldo, is(closeTo(0d, DELTA)));
        assertThat((double) c.getSobregiro(), is(closeTo(5000d, DELTA)));
        assertThat(c.numRetiros, is(equalTo(1)));
    }

    @Test
    void retirarCantidadNoPositivaLanzaExcepcion() {
        CuentaCorriente c = new CuentaCorriente(10000f, 5f);
        assertThrows(IllegalArgumentException.class, () -> c.retirar(0f));
    }

    @Test
    void consignarReduceSobregiroParcialmente() {
        CuentaCorriente c = new CuentaCorriente(10000f, 5f);
        c.retirar(15000f); // saldo=0, sobregiro=5000
        c.consignar(2000f); // saldo=2000, no alcanza para cubrir sobregiro
        assertThat((double) c.saldo, is(closeTo(0d, DELTA)));
        assertThat((double) c.getSobregiro(), is(closeTo(3000d, DELTA)));
    }

    @Test
    void consignarCubreSobregiroCompletamente() {
        CuentaCorriente c = new CuentaCorriente(10000f, 5f);
        c.retirar(15000f); // saldo=0, sobregiro=5000
        c.consignar(8000f); // saldo=8000, cubre sobregiro de 5000
        assertThat((double) c.saldo, is(closeTo(3000d, DELTA)));
        assertThat((double) c.getSobregiro(), is(closeTo(0d, DELTA)));
    }

    @Test
    void consignarSinSobregiroSoloAumentaSaldo() {
        CuentaCorriente c = new CuentaCorriente(10000f, 5f);
        c.consignar(1000f);
        assertThat((double) c.saldo, is(closeTo(11000d, DELTA)));
        assertThat((double) c.getSobregiro(), is(closeTo(0d, DELTA)));
    }

    @Test
    void extractoMensualCalculaInteresYRestaComision() {
        CuentaCorriente c = new CuentaCorriente(10000f, 12f);
        c.comisionMensual = 1000f;
        c.extractoMensual();
        // saldo tras comision: 9000, interes = 9000*0.12/12 = 90
        assertThat((double) c.saldo, is(closeTo(9090d, DELTA)));
    }

    @Test
    void imprimirRetornaSaldoComisionTransaccionesYSobregiro() {
        CuentaCorriente c = new CuentaCorriente(10000f, 5f);
        c.retirar(15000f);
        c.consignar(1000f);
        String resultado = c.imprimir();
        assertThat(resultado, allOf(
                containsString("Saldo"),
                containsString("Comision mensual"),
                containsString("Transacciones: 2"),
                containsString("Sobregiro")
        ));
    }
}