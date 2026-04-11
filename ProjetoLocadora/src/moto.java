public class moto extends Veiculo {
    //um novo atributo cilindrada
    //se cilindrada > 300 : acrescimo de 15%

    private int cilindrada;

    public moto(String marca, String modelo, int ano, String placa, double precoBase, int cilindrada){
        super(marca, modelo, ano, placa, precoBase);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public double calcularDiaria() {
        if (getCilindrada() > 300) {
            return getPrecoBase() * 1.15;
        }

        return getPrecoBase();

}
    public String exibirDados() {
        return super.exibirDados() + " " + cilindrada;
    }
   }
