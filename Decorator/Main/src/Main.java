import Components.*;
import Condiments.*;

public class Main {
    public static void main(String[] args) {
        Vehiculo v1 = new ZenithMT();
        v1 = new MallaCarga(v1);
        v1 = new Tapete(v1);
        System.out.println(v1.getDescripcion() + " " + v1.costo() + "\n");

        Vehiculo v2 = new VibrantMT();
        v2 = new KitBoton(v2);
        v2 = new Pernos(v2);
        System.out.println(v2.getDescripcion() + " " + v2.costo() + "\n");

        Vehiculo v3 = new GTLineAT();
        v3 = new MallaCarga(v3);
        v3 = new Tapete(v3);
        v3 = new KitBoton(v3);
        v3 = new Pernos(v3);
        System.out.println(v3.getDescripcion() + " " + v3.costo() + "\n");
    }
}
