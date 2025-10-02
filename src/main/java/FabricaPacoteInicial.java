public class FabricaPacoteInicial implements FabricaAbstrata {
    @Override
    public Hospedagem createHospedagem() {
        return new HospedagemUmaEstrela();
    }

    @Override
    public Voo createVoo() {
        return new VooClasseEconomica();
    }

    @Override
    public Carro createCarro() {
        return new CarroPopular();
    }
}
