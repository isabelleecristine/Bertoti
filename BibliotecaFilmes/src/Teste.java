import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class Teste {

    @Test
    void test(){

        HBO bib = new HBO();
        bib.cadastrarFilme(new Filme("Interestelar","Jonathan Nolan e Christopher Nolan","Ficção científica, drama e aventura"));
        assertEquals(1,bib.getFilmes().size());
        List<Filme>encontrados = bib.buscarFilmeTituloAutor(new Filme("Interestelar","Jonathan Nolan e Christopher Nolan","Ficção científica, drama e aventura"));
        assertEquals(1,encontrados.size());
    }
}