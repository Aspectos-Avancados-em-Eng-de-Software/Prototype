package padroescriacao.prototype;

public class Veiculo implements Cloneable {
    private String marca;
    private String modelo;
    private Motor motor;
    private int anoFabricacao;

    public Veiculo(String marca, String modelo, Motor motor, int anoFabricacao) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
        this.anoFabricacao = anoFabricacao;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    @Override
    public Veiculo clone() throws CloneNotSupportedException {
        Veiculo veiculoClone = (Veiculo) super.clone();
        veiculoClone.motor = (Motor) veiculoClone.motor.clone();
        return veiculoClone;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", motor=" + motor +
                ", anoFabricacao=" + anoFabricacao +
                '}';
    }
}

