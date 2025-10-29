package Condiments;

import Components.Vehiculo;

public class MallaCarga extends VehiculoDecorator{

    Vehiculo vehiculo;

    public MallaCarga(Vehiculo vehiculo){
        this.vehiculo = vehiculo;
    }

    @Override
    public String getDescripcion(){
        return vehiculo.getDescripcion() + ", Malla de carga";
    }

    @Override
    public double cost() {
        return 27.5 + vehiculo.cost();
    }

}
