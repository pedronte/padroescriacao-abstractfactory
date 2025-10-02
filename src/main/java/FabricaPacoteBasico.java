public class FabricaPacoteBasico implements FabricaAbstrata {
    @Override
    public Hospedagem createHospedagem() {
        return new HospedagemDuasEstrelas();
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
