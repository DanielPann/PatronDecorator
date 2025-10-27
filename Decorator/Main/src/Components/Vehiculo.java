package Components;
public abstract class Vehiculo {
    String descripcion = "Vehiculo marca KIA";

    public String getDescripcion(){
        return descripcion;
    }
    
    public abstract double cost();
}
