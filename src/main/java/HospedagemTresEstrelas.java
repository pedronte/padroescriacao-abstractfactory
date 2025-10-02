public class HospedagemTresEstrelas implements Hospedagem {
    @Override
    public String getDescricao() {
        return "Hospedagem três estrelas";
    }

    @Override
    public boolean cafeManhaIncluso() {
        return true;
    }

    @Override
    public boolean almocoIncluso() {
        return false;
    }

    @Override
    public boolean jantarIncluso() {
        return false;
    }
}
