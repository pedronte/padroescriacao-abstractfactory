public class HospedagemQuatroEstrelas implements Hospedagem {
    @Override
    public String getDescricao() {
        return "Hospedagem quatro estrelas";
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
        return true;
    }
}
