public abstract class Forma {
    protected double area;

    public Forma(double area) {
        this.area = area;
    }
    public abstract double CalcularArea();

    public void mostrarArea(){
        System.out.println("Area: " + CalcularArea());
    }

}
