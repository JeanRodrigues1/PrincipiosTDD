import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import exc1.Triangulo;

public class TrianguloTest {
    @Test
    public void validarTrianguloEquilatero(){
        Triangulo equilatero = new Triangulo();
        String resultado = equilatero.classificar(2, 2, 2);

        assertEquals("Equilátero", resultado);
    }

    @Test
    public void validarTrianguloIsosceles(){
        Triangulo isosceles = new Triangulo();
        String resultado1 = isosceles.classificar(3, 3, 4);
        String resultado2 = isosceles.classificar(4, 3, 3);
        String resultado3 = isosceles.classificar(3, 4,3);             

        assertEquals("Isósceles", resultado1);
        assertEquals("Isósceles", resultado2);
        assertEquals("Isósceles", resultado3);
    }

    @Test
    public void validarTrianguloEscaleno(){
        Triangulo escaleno = new Triangulo();
        String resultado = escaleno.classificar(2, 3, 4);

        assertEquals("Escaleno", resultado);
        }

    @Test
    public void validarComValorZero(){
        Triangulo cut = new Triangulo();
        String resultado = cut.classificar(2, 3, 0);

        assertEquals("Inválido", resultado);
    }

    @Test
    public void validarComValorNegativo(){
        Triangulo cut = new Triangulo();
        String resultado = cut.classificar(1, -3, 7);

        assertEquals("Inválido", resultado);
    }

    @Test
    public void validarSomaDosLados(){
        Triangulo cut = new Triangulo();
        String resultadoC = cut.classificar(1, 2, 3);
        String resultadoB = cut.classificar(1, 4, 3);
        String resultadoA = cut.classificar(5, 2, 3);

        assertEquals("Inválido", resultadoC);
        assertEquals("Inválido", resultadoB);
        assertEquals("Inválido", resultadoA);
    }

    @Test
    public void validarLadosMenores(){
        Triangulo cut = new Triangulo();
        String resultadoA = cut.classificar(10, 2, 2);
        String resultadoB = cut.classificar(2, 15, 2);
        String resultadoC = cut.classificar(5, 2, 9);

        assertEquals("Inválido", resultadoA);
        assertEquals("Inválido", resultadoB);
        assertEquals("Inválido", resultadoC);                
    }

    @Test
    public void validarTodosLadosZero(){
        Triangulo cut = new Triangulo();
        String resultado = cut.classificar(0, 0, 0);

        assertEquals("Inválido", resultado);
    }
}
