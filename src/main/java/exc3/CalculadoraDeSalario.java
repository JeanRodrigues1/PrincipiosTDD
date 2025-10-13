package exc3;

public class CalculadoraDeSalario {

    public double calcula(Funcionario funcionario) {
        switch (funcionario.getCargo()) {
            case DESENVOLVEDOR:
                if (funcionario.getSalarioBase() >= 3000.0) {
                    return funcionario.getSalarioBase() * 0.80;
                } else {
                    return funcionario.getSalarioBase() * 0.90; 
                }
            case DBA:
            case TESTADOR:
                if (funcionario.getSalarioBase() >= 2000.0) {
                    return funcionario.getSalarioBase() * 0.75;
                } else {
                    return funcionario.getSalarioBase() * 0.85; 
                }

            case GERENTE:
                if (funcionario.getSalarioBase() >= 5000.0) {
                    return funcionario.getSalarioBase() * 0.70;
                } else {
                    return funcionario.getSalarioBase() * 0.80;
                }

            default:
                throw new IllegalArgumentException("Cargo inválido ou não especificado.");
        }
    }
}