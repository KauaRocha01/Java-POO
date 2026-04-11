public class Main {
    public static void main(String[] args) {

        Carro carro1 = new Carro("Porshe", "Cayanne", 2027, "hhh-8888", 2350, 2);
        moto moto1 = new moto("bmw", "r 1200 gs", 2022, "777-999",
                190, 1750);

       carro1.setAno(2027);

        System.out.println(carro1.exibirDados());
        System.out.println(moto1.exibirDados());


        Locadora locadora = new Locadora();

        locadora.adicionarVeiculo(new Carro ("Porshe", "Cayanee", 2025, "hhh-888", 2350, 2));
        locadora.adicionarVeiculo(new moto("Suzuki", "Hayabusa", 2005, "jjj-1111", 190, 1000));
        locadora.adicionarVeiculo(carro1);
        locadora.adicionarVeiculo(moto1);

        locadora.listarVeiculo();




    }
}
