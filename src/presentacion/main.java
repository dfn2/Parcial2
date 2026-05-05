package presentacion;

import negocio.parcial;

public class main {

    public static void main(String[] args) {

        parcial p = new parcial();

        try {

            int resultado = p.potencia(0,0);

            System.out.println(
                    "Resultado: " + resultado);

        }
        catch(Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }
}