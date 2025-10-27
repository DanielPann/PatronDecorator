package Condiments;

import Components.Vehiculo;

public class KitBoton {
    Vehiculo vehiculo;

    public KitBoton(Vehiculo vehiculo){
        this.vehiculo = vehiculo;
    }

    public String getDescripcion(){
        return vehiculo.getDescripcion() + ", Kit boton";
    }

    public double cost() {
        return 375 + vehiculo.cost();
    }
}
