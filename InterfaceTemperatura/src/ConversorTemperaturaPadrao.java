public class ConversorTemperaturaPadrao implements ConversorTemperatura {
    private double grausCelsius;
    private double grausFahreint;

    public double getGrausFahreint() {
        return grausFahreint;
    }

    public void setGrausFahreint(double grausFahreint) {
        this.grausFahreint = grausFahreint;
    }

    public double getGrausCelsius() {
        return grausCelsius;
    }

    public void setGrausCelsius(double grausCelsius) {
        this.grausCelsius = grausCelsius;
    }


    @Override
    public double getCelsiusParaFahreint() {
        return (grausCelsius * 1.8) + 32;
    }

    @Override
    public double getFahrenheitParaCelsius() {
        return (grausFahreint - 32) / 1.8;
    }
}
