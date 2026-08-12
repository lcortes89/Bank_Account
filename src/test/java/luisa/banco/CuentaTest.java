package luisa.banco;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CuentaTest {

    private static final double DELTA = 0.001d;
    private Cuenta cuenta;

    @BeforeEach
    void setUp() {
        cuenta = new Cuenta(100000f, 12f);
    }

    @Test
    void constructorInicializaAtributos() {
        assertThat((double) cuenta.saldo, is(closeTo(100000d, DELTA)));
        assertThat((double) cuenta.tasaAnual, is(closeTo(12d, DELTA)));
        assertThat(cuenta.numConsignaciones, is(equalTo(0)));
        assertThat(cuenta.numRetiros, is(equalTo(0)));
        assertThat((double) cuenta.comisionMensual, is(closeTo(0d, DELTA)));
    }

    @Test
    void consignarActualizaSaldoYContador() {
        cuenta.consignar(5000f);
        assertThat((double) cuenta.saldo, is(closeTo(105000d, DELTA)));
        assertThat(cuenta.numConsignaciones, is(equalTo(1)));
    }

    @Test
    void consignarCantidadNoPositivaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> cuenta.consignar(0f));
        assertThrows(IllegalArgumentException.class, () -> cuenta.consignar(-10f));
    }

    @Test
    void retirarActualizaSaldoYContador() {
        cuenta.retirar(20000f);
        assertThat((double) cuenta.saldo, is(closeTo(80000d, DELTA)));
        assertThat(cuenta.numRetiros, is(equalTo(1)));
    }

    @Test
    void retirarMasDelSaldoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> cuenta.retirar(200000f));
        assertThat((double) cuenta.saldo, is(closeTo(100000d, DELTA)));
        assertThat(cuenta.numRetiros, is(equalTo(0)));
    }

    @Test
    void retirarCantidadNoPositivaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> cuenta.retirar(0f));
        assertThrows(IllegalArgumentException.class, () -> cuenta.retirar(-5f));
    }

    @Test
    void calcularInteresMensualSumaAlSaldo() {
        cuenta.calcularInteresMensual();
        // interes = 100000 * (12/100) / 12 = 1000
        assertThat((double) cuenta.saldo, is(closeTo(101000d, DELTA)));
    }

    @Test
    void extractoMensualRestaComisionYCalculaInteres() {
        cuenta.comisionMensual = 2000f;
        cuenta.extractoMensual();
        // saldo despues de comision: 98000, interes = 98000*0.12/12 = 980
        assertThat((double) cuenta.saldo, is(closeTo(98980d, DELTA)));
    }

    @Test
    void imprimirContieneValoresDeAtributos() {
        cuenta.consignar(1000f);
        cuenta.retirar(500f);
        String resultado = cuenta.imprimir();
        assertThat(resultado, allOf(
                containsString("Saldo"),
                containsString("Numero de consignaciones: 1"),
                containsString("Numero de retiros: 1"),
                containsString("Tasa anual"),
                containsString("Comision mensual")
        ));
    }
}