public class VooClasseEconomica implements Voo {

    @Override
    public String getDescricao() {
        return "Voo classe econômica";
    }

    @Override
    public String getAssento() {
        return "Assento simples";
    }

    @Override
    public String getRefeicaoBordo() {
        return "Água";
    }
}
