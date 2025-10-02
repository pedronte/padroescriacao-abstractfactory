public class HospedagemUmaEstrela implements Hospedagem {
    @Override
    public String getDescricao() {
        return "Hospedagem uma estrela";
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
