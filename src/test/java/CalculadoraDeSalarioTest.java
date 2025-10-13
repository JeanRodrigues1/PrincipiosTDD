

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import exc3.CalculadoraDeSalario;
import exc3.Cargo;
import exc3.Funcionario;

public class CalculadoraDeSalarioTest {

    private final CalculadoraDeSalario calculadora = new CalculadoraDeSalario();
    private static final double DELTA = 0.001; // Margem de erro para comparação de doubles

    @Test
    public void deveCalcularSalarioParaDesenvolvedorComSalarioAcimaDoLimite() {
        Funcionario funcionario = new Funcionario();
        funcionario.setCargo(Cargo.DESENVOLVEDOR);
        funcionario.setSalarioBase(3000.00);
        
        double salarioLiquido = calculadora.calcula(funcionario);
        
        assertEquals(2400.00, salarioLiquido, DELTA); // 3000 * 0.80
    }

    @Test
    public void deveCalcularSalarioParaDesenvolvedorComSalarioAbaixoDoLimite() {
        Funcionario funcionario = new Funcionario();
        funcionario.setCargo(Cargo.DESENVOLVEDOR);
        funcionario.setSalarioBase(2999.99);
        
        double salarioLiquido = calculadora.calcula(funcionario);
        
        assertEquals(2699.991, salarioLiquido, DELTA); // 2999.99 * 0.90
    }

    @Test
    public void deveCalcularSalarioParaDbaComSalarioAcimaDoLimite() {
        Funcionario funcionario = new Funcionario();
        funcionario.setCargo(Cargo.DBA);
        funcionario.setSalarioBase(2000.00);
        
        double salarioLiquido = calculadora.calcula(funcionario);
        
        assertEquals(1500.00, salarioLiquido, DELTA); // 2000 * 0.75
    }

    @Test
    public void deveCalcularSalarioParaDbaComSalarioAbaixoDoLimite() {
        Funcionario funcionario = new Funcionario();
        funcionario.setCargo(Cargo.DBA);
        funcionario.setSalarioBase(1999.99);
        
        double salarioLiquido = calculadora.calcula(funcionario);
        
        assertEquals(1699.9915, salarioLiquido, DELTA); // 1999.99 * 0.85
    }

    @Test
    public void deveCalcularSalarioParaTestadorComSalarioAcimaDoLimite() {
        Funcionario funcionario = new Funcionario();
        funcionario.setCargo(Cargo.TESTADOR);
        funcionario.setSalarioBase(2000.00);
        
        double salarioLiquido = calculadora.calcula(funcionario);
        
        assertEquals(1500.00, salarioLiquido, DELTA); // 2000 * 0.75
    }

    @Test
    public void deveCalcularSalarioParaTestadorComSalarioAbaixoDoLimite() {
        Funcionario funcionario = new Funcionario();
        funcionario.setCargo(Cargo.TESTADOR);
        funcionario.setSalarioBase(1999.99);
        
        double salarioLiquido = calculadora.calcula(funcionario);
        
        assertEquals(1699.9915, salarioLiquido, DELTA); // 1999.99 * 0.85
    }

    @Test
    public void deveCalcularSalarioParaGerenteComSalarioAcimaDoLimite() {
        Funcionario funcionario = new Funcionario();
        funcionario.setCargo(Cargo.GERENTE);
        funcionario.setSalarioBase(5000.00);
        
        double salarioLiquido = calculadora.calcula(funcionario);
        
        assertEquals(3500.00, salarioLiquido, DELTA); // 5000 * 0.70
    }

    @Test
    public void deveCalcularSalarioParaGerenteComSalarioAbaixoDoLimite() {
        Funcionario funcionario = new Funcionario();
        funcionario.setCargo(Cargo.GERENTE);
        funcionario.setSalarioBase(4999.99);
        
        double salarioLiquido = calculadora.calcula(funcionario);
        
        assertEquals(3999.992, salarioLiquido, DELTA); // 4999.99 * 0.80
    }
}