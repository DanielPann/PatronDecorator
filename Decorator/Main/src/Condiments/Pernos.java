package Condiments;

import Components.Vehiculo;

public class Pernos extends VehiculoDecorator {
    Vehiculo vehiculo;

    public Pernos(Vehiculo vehiculo){
        this.vehiculo = vehiculo;
    }

    public String getDescripcion(){
        return vehiculo.getDescripcion() + ", Pernos";
    }

    public double cost() {
        return 39 + vehiculo.cost();
    }
}
