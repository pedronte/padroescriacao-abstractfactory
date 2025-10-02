public class HospedagemDuasEstrelas implements Hospedagem {
    @Override
    public String getDescricao() {
        return "Hospedagem duas estrelas";
    }

    @Override
    public boolean cafeManhaIncluso() {
        return false;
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
