package Condiments;

import Components.Vehiculo;

public class MallaCarga extends VehiculoDecorator{

    Vehiculo vehiculo;

    public MallaCarga(Vehiculo vehiculo){
        this.vehiculo = vehiculo;
    }

    public String getDescripcion(){
        return vehiculo.getDescripcion() + ", Malla de carga";
    }

    public double cost() {
        return 27.5 + vehiculo.cost();
    }

}
