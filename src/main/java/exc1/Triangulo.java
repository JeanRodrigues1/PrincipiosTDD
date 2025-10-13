package exc1;
public class Triangulo {

    public String classificar(int ladoA, int ladoB, int ladoC) {
        if ((ladoA <= 0 || ladoB <= 0 || ladoC <= 0) ||
            (ladoA + ladoB <= ladoC || ladoA + ladoC <= ladoB || ladoB + ladoC <= ladoA)) {
            return "Inválido";
        }

        if (ladoA == ladoB && ladoB == ladoC) {
            return "Equilátero";
        } else if (ladoA == ladoB || ladoB == ladoC || ladoA == ladoC) {
            return "Isósceles";
        } else {
            return "Escaleno";
        }
    }
}