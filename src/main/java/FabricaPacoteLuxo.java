public class FabricaPacoteLuxo implements FabricaAbstrata {
    @Override
    public Hospedagem createHospedagem() {
        return new HospedagemCincoEstrelas();
    }

    @Override
    public Voo createVoo() {
        return new VooPrimeiraClasse();
    }

    @Override
    public Carro createCarro() {
        return new CarroPremium();
    }
}
