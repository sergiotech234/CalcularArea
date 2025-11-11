public class Circulo extends Forma {
    private double radio;

    public Circulo(double area, double radio) {
        super(area);
        this.radio = radio;
    }


    @Override
    public double CalcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }

    @Override
    public void mostrarArea() {
        super.mostrarArea();
    }
}
