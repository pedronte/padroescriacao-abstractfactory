public class FabricaPacotePremium implements FabricaAbstrata {
    @Override
    public Hospedagem createHospedagem() {
        return new HospedagemQuatroEstrelas();
    }

    @Override
    public Voo createVoo() {
        return new VooClassePremium();
    }

    @Override
    public Carro createCarro() {
        return new CarroPremium();
    }
}
