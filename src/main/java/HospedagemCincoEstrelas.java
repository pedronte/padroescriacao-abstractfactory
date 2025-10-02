public class HospedagemCincoEstrelas implements Hospedagem {
    @Override
    public String getDescricao() {
        return "Hospedagem cinco estrelas";
    }

    @Override
    public boolean cafeManhaIncluso() {
        return true;
    }

    @Override
    public boolean almocoIncluso() {
        return true;
    }

    @Override
    public boolean jantarIncluso() {
        return true;
    }
}
