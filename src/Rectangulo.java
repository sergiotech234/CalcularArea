public class Rectangulo extends Forma {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura,double area ) {
        super(area);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double CalcularArea() {
        return base*altura;
    }

    @Override
    public void mostrarArea() {
        super.mostrarArea();
    }
}
