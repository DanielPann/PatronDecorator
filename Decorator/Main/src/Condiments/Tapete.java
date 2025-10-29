package Condiments;

import Components.Vehiculo;

public class Tapete extends VehiculoDecorator {
    Vehiculo vehiculo;

    public Tapete(Vehiculo vehiculo){
        this.vehiculo = vehiculo;
    }

    @Override
    public String getDescripcion(){
        return vehiculo.getDescripcion() + ", Tapete";
    }

    @Override
    public double cost() {
        return 23 + vehiculo.cost();
    }
}
