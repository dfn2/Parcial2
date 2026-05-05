package negocio;

public class parcial {

    public int potencia(int b, int e) {

        if (e < 0) {
            throw new IllegalArgumentException(
                    "El exponente no puede ser negativo");
        }

        if (b == 0 && e == 0) {
            throw new IllegalArgumentException(
                    "0^0 no está definido");
        }

        long resultado = 1;

        for (int i = 0; i < e; i++) {

            resultado *= b;

            if (resultado > Integer.MAX_VALUE ||
                    resultado < Integer.MIN_VALUE) {

                throw new ArithmeticException(
                        "Overflow");
            }
        }

        return (int) resultado;
    }
}
