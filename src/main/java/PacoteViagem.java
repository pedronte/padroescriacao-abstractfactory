public class PacoteViagem {
    private final Hospedagem hospedagem;
    private final Voo voo;
    private final Carro carro;

    public PacoteViagem(FabricaAbstrata fabrica) {
        this.hospedagem = fabrica.createHospedagem();
        this.voo = fabrica.createVoo();
        this.carro = fabrica.createCarro();
    }

    public String imprimirHospedagem() {
        return this.hospedagem.getDescricao();
    }

    public boolean imprimirCafeManhaIncluso() {
        return this.hospedagem.cafeManhaIncluso();
    }

    public boolean imprimirAlmocoIncluso() {
        return this.hospedagem.almocoIncluso();
    }

    public boolean imprimirJantarIncluso() {
        return this.hospedagem.jantarIncluso();
    }

    public String imprimirVoo() {
        return this.voo.getDescricao();
    }

    public String imprimirAssento() {
        return this.voo.getAssento();
    }

    public String imprimirRefeicaoBordo() {
        return this.voo.getRefeicaoBordo();
    }

    public String imprimirCarro() {
        return this.carro.getDescricao();
    }
}
