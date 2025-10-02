import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PacoteViagemTest {
    @Test
    void deveImprimirHospedagemInicial() {
        FabricaAbstrata fabrica = new FabricaPacoteInicial();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Hospedagem uma estrela", pacoteViagem.imprimirHospedagem());
    }

    @Test
    void deveImprimirCafeManhaInclusoInicial() {
        FabricaAbstrata fabrica = new FabricaPacoteInicial();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirCafeManhaIncluso());
    }

    @Test
    void deveImprimirAlmocoInclusoInicial() {
        FabricaAbstrata fabrica = new FabricaPacoteInicial();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirAlmocoIncluso());
    }

    @Test
    void deveImprimirJantarInclusoInicial() {
        FabricaAbstrata fabrica = new FabricaPacoteInicial();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirJantarIncluso());
    }

    @Test
    void deveImprimirVooInicial() {
        FabricaAbstrata fabrica = new FabricaPacoteInicial();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Voo classe econômica", pacoteViagem.imprimirVoo());
    }

    @Test
    void deveImprimirAssentoInicial() {
        FabricaAbstrata fabrica = new FabricaPacoteInicial();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Assento simples", pacoteViagem.imprimirAssento());
    }

    @Test
    void deveImprimirRefeicaoBordoInicial() {
        FabricaAbstrata fabrica = new FabricaPacoteInicial();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Água", pacoteViagem.imprimirRefeicaoBordo());
    }

    @Test
    void deveImprimirCarroInicial() {
        FabricaAbstrata fabrica = new FabricaPacoteInicial();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Carro popular", pacoteViagem.imprimirCarro());
    }

    @Test
    void deveImprimirHospedagemBasico() {
        FabricaAbstrata fabrica = new FabricaPacoteBasico();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Hospedagem duas estrelas", pacoteViagem.imprimirHospedagem());
    }

    @Test
    void deveImprimirCafeManhaInclusoBasico() {
        FabricaAbstrata fabrica = new FabricaPacoteBasico();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirCafeManhaIncluso());
    }

    @Test
    void deveImprimirAlmocoInclusoBasico() {
        FabricaAbstrata fabrica = new FabricaPacoteBasico();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirAlmocoIncluso());
    }

    @Test
    void deveImprimirJantarInclusoBasico() {
        FabricaAbstrata fabrica = new FabricaPacoteBasico();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirJantarIncluso());
    }

    @Test
    void deveImprimirVooBasico() {
        FabricaAbstrata fabrica = new FabricaPacoteBasico();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Voo classe econômica", pacoteViagem.imprimirVoo());
    }

    @Test
    void deveImprimirAssentoBasico() {
        FabricaAbstrata fabrica = new FabricaPacoteBasico();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Assento simples", pacoteViagem.imprimirAssento());
    }

    @Test
    void deveImprimirRefeicaoBordoBasico() {
        FabricaAbstrata fabrica = new FabricaPacoteBasico();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Água", pacoteViagem.imprimirRefeicaoBordo());
    }

    @Test
    void deveImprimirCarroBasico() {
        FabricaAbstrata fabrica = new FabricaPacoteBasico();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Carro popular", pacoteViagem.imprimirCarro());
    }

    @Test
    void deveImprimirHospedagemIntermediario() {
        FabricaAbstrata fabrica = new FabricaPacoteIntermediario();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Hospedagem três estrelas", pacoteViagem.imprimirHospedagem());
    }

    @Test
    void deveImprimirCafeManhaInclusoIntermediario() {
        FabricaAbstrata fabrica = new FabricaPacoteIntermediario();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(true, pacoteViagem.imprimirCafeManhaIncluso());
    }

    @Test
    void deveImprimirAlmocoInclusoIntermediario() {
        FabricaAbstrata fabrica = new FabricaPacoteIntermediario();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirAlmocoIncluso());
    }

    @Test
    void deveImprimirJantarInclusoIntermediario() {
        FabricaAbstrata fabrica = new FabricaPacoteIntermediario();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirJantarIncluso());
    }

    @Test
    void deveImprimirVooIntermediario() {
        FabricaAbstrata fabrica = new FabricaPacoteIntermediario();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Voo classe executiva", pacoteViagem.imprimirVoo());
    }

    @Test
    void deveImprimirAssentoIntermediario() {
        FabricaAbstrata fabrica = new FabricaPacoteIntermediario();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Assento confort", pacoteViagem.imprimirAssento());
    }

    @Test
    void deveImprimirRefeicaoBordoIntermediario() {
        FabricaAbstrata fabrica = new FabricaPacoteIntermediario();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Chips de batata", pacoteViagem.imprimirRefeicaoBordo());
    }

    @Test
    void deveImprimirCarroIntermediario() {
        FabricaAbstrata fabrica = new FabricaPacoteIntermediario();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Carro SUV", pacoteViagem.imprimirCarro());
    }

    @Test
    void deveImprimirHospedagemFamilia() {
        FabricaAbstrata fabrica = new FabricaPacoteFamilia();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Hospedagem três estrelas", pacoteViagem.imprimirHospedagem());
    }

    @Test
    void deveImprimirCafeManhaInclusoFamilia() {
        FabricaAbstrata fabrica = new FabricaPacoteFamilia();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(true, pacoteViagem.imprimirCafeManhaIncluso());
    }

    @Test
    void deveImprimirAlmocoInclusoFamilia() {
        FabricaAbstrata fabrica = new FabricaPacoteFamilia();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirAlmocoIncluso());
    }

    @Test
    void deveImprimirJantarInclusoFamilia() {
        FabricaAbstrata fabrica = new FabricaPacoteFamilia();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirJantarIncluso());
    }

    @Test
    void deveImprimirVooFamilia() {
        FabricaAbstrata fabrica = new FabricaPacoteFamilia();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Voo classe executiva", pacoteViagem.imprimirVoo());
    }

    @Test
    void deveImprimirAssentoFamilia() {
        FabricaAbstrata fabrica = new FabricaPacoteFamilia();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Assento confort", pacoteViagem.imprimirAssento());
    }

    @Test
    void deveImprimirRefeicaoBordoFamilia() {
        FabricaAbstrata fabrica = new FabricaPacoteFamilia();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Chips de batata", pacoteViagem.imprimirRefeicaoBordo());
    }

    @Test
    void deveImprimirCarroFamilia() {
        FabricaAbstrata fabrica = new FabricaPacoteFamilia();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Carro minivan", pacoteViagem.imprimirCarro());
    }

    @Test
    void deveImprimirHospedagemPremium() {
        FabricaAbstrata fabrica = new FabricaPacotePremium();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Hospedagem quatro estrelas", pacoteViagem.imprimirHospedagem());
    }

    @Test
    void deveImprimirCafeManhaInclusoPremium() {
        FabricaAbstrata fabrica = new FabricaPacotePremium();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(true, pacoteViagem.imprimirCafeManhaIncluso());
    }

    @Test
    void deveImprimirAlmocoInclusoPremium() {
        FabricaAbstrata fabrica = new FabricaPacotePremium();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(false, pacoteViagem.imprimirAlmocoIncluso());
    }

    @Test
    void deveImprimirJantarInclusoPremium() {
        FabricaAbstrata fabrica = new FabricaPacotePremium();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(true, pacoteViagem.imprimirJantarIncluso());
    }

    @Test
    void deveImprimirVooPremium() {
        FabricaAbstrata fabrica = new FabricaPacotePremium();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Voo classe premium", pacoteViagem.imprimirVoo());
    }

    @Test
    void deveImprimirAssentoPremium() {
        FabricaAbstrata fabrica = new FabricaPacotePremium();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Assento premium", pacoteViagem.imprimirAssento());
    }

    @Test
    void deveImprimirRefeicaoBordoPremium() {
        FabricaAbstrata fabrica = new FabricaPacotePremium();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Filé Mignon com fetuccine ao molho branco", pacoteViagem.imprimirRefeicaoBordo());
    }

    @Test
    void deveImprimirCarroPremium() {
        FabricaAbstrata fabrica = new FabricaPacotePremium();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Carro premium", pacoteViagem.imprimirCarro());
    }

    @Test
    void deveImprimirHospedagemLuxo() {
        FabricaAbstrata fabrica = new FabricaPacoteLuxo();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Hospedagem cinco estrelas", pacoteViagem.imprimirHospedagem());
    }

    @Test
    void deveImprimirCafeManhaInclusoLuxo() {
        FabricaAbstrata fabrica = new FabricaPacoteLuxo();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(true, pacoteViagem.imprimirCafeManhaIncluso());
    }

    @Test
    void deveImprimirAlmocoInclusoLuxo() {
        FabricaAbstrata fabrica = new FabricaPacoteLuxo();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(true, pacoteViagem.imprimirAlmocoIncluso());
    }

    @Test
    void deveImprimirJantarInclusoLuxo() {
        FabricaAbstrata fabrica = new FabricaPacoteLuxo();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals(true, pacoteViagem.imprimirJantarIncluso());
    }

    @Test
    void deveImprimirVooLuxo() {
        FabricaAbstrata fabrica = new FabricaPacoteLuxo();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Voo primeira classe", pacoteViagem.imprimirVoo());
    }

    @Test
    void deveImprimirAssentoLuxo() {
        FabricaAbstrata fabrica = new FabricaPacoteLuxo();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Assento cama", pacoteViagem.imprimirAssento());
    }

    @Test
    void deveImprimirRefeicaoBordoLuxo() {
        FabricaAbstrata fabrica = new FabricaPacoteLuxo();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Refeição gourmet", pacoteViagem.imprimirRefeicaoBordo());
    }

    @Test
    void deveImprimirCarroLuxo() {
        FabricaAbstrata fabrica = new FabricaPacoteLuxo();
        PacoteViagem pacoteViagem = new PacoteViagem(fabrica);
        assertEquals("Carro premium", pacoteViagem.imprimirCarro());
    }
}
