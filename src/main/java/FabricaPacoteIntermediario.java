public class FabricaPacoteIntermediario implements FabricaAbstrata {
    @Override
    public Hospedagem createHospedagem() {
        return new HospedagemTresEstrelas();
    }

    @Override
    public Voo createVoo() {
        return new VooClasseExecutiva();
    }

    @Override
    public Carro createCarro() {
        return new CarroSUV();
    }
}
