package padroescriacao.prototype;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VeiculoTest {

    @Test
    void testClone() throws CloneNotSupportedException {
        Motor motorOriginal = new Motor("Gasolina", 150);
        Veiculo veiculoOriginal = new Veiculo("Ford", "Focus", motorOriginal, 2020);

        Veiculo veiculoClone = veiculoOriginal.clone();

        // 1. Verificar se o clone é uma nova instância
        assertNotSame(veiculoOriginal, veiculoClone);

        // 2. Verificar se os atributos primitivos/String são iguais (cópia rasa)
        assertEquals(veiculoOriginal.getMarca(), veiculoClone.getMarca());
        assertEquals(veiculoOriginal.getModelo(), veiculoClone.getModelo());
        assertEquals(veiculoOriginal.getAnoFabricacao(), veiculoClone.getAnoFabricacao());

        // 3. Verificar se o objeto Motor é uma nova instância (cópia profunda)
        assertNotSame(veiculoOriginal.getMotor(), veiculoClone.getMotor());
        assertEquals(veiculoOriginal.getMotor().getTipo(), veiculoClone.getMotor().getTipo());
        assertEquals(veiculoOriginal.getMotor().getPotencia(), veiculoClone.getMotor().getPotencia());
    }

    @Test
    void testMudancaNoCloneNaoAfetaOriginal() throws CloneNotSupportedException {
        Motor motorOriginal = new Motor("Gasolina", 150);
        Veiculo veiculoOriginal = new Veiculo("Ford", "Focus", motorOriginal, 2020);

        Veiculo veiculoClone = veiculoOriginal.clone();

        // Alterar atributos do clone
        veiculoClone.setMarca("Chevrolet");
        veiculoClone.setModelo("Onix");
        veiculoClone.setAnoFabricacao(2022);
        veiculoClone.getMotor().setTipo("Etanol");
        veiculoClone.getMotor().setPotencia(110);

        // Verificar se o original não foi alterado (atributos primitivos/String)
        assertEquals("Ford", veiculoOriginal.getMarca());
        assertEquals("Focus", veiculoOriginal.getModelo());
        assertEquals(2020, veiculoOriginal.getAnoFabricacao());

        // Verificar se o original não foi alterado (objeto referenciado - Motor)
        assertEquals("Gasolina", veiculoOriginal.getMotor().getTipo());
        assertEquals(150, veiculoOriginal.getMotor().getPotencia());
    }

    @Test
    void testMudancaNoOriginalNaoAfetaClone() throws CloneNotSupportedException {
        Motor motorOriginal = new Motor("Gasolina", 150);
        Veiculo veiculoOriginal = new Veiculo("Ford", "Focus", motorOriginal, 2020);

        Veiculo veiculoClone = veiculoOriginal.clone();

        // Alterar atributos do original
        veiculoOriginal.setMarca("Volkswagen");
        veiculoOriginal.getMotor().setTipo("Diesel");

        // Verificar se o clone não foi alterado (atributos primitivos/String)
        assertEquals("Ford", veiculoClone.getMarca());
        assertEquals("Focus", veiculoClone.getModelo());
        assertEquals(2020, veiculoClone.getAnoFabricacao());

        // Verificar se o clone não foi alterado (objeto referenciado - Motor)
        assertEquals("Gasolina", veiculoClone.getMotor().getTipo());
        assertEquals(150, veiculoClone.getMotor().getPotencia());
    }
}

