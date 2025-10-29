package Condiments;

import Components.Vehiculo;

public class Pernos extends VehiculoDecorator {
    Vehiculo vehiculo;

    public Pernos(Vehiculo vehiculo){
        this.vehiculo = vehiculo;
    }

    @Override
    public String getDescripcion(){
        return vehiculo.getDescripcion() + ", Pernos";
    }

    @Override
    public double cost() {
        return 39 + vehiculo.cost();
    }
}
