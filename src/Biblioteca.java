import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

public class Biblioteca{
    private List<Livro> livros;
    private List<Usuario> usuarios;
    private List<LivrosEmprestados> livrosEmprestados;

    public Biblioteca(List<Livro> livros, List<Usuario> usuarios, List<LivrosEmprestados> livrosEmprestados) {
        this.livros = livros;
        this.usuarios = usuarios;
        this.livrosEmprestados = livrosEmprestados;
    }

    public Stream<LivrosEmprestados> getStreamLivrosEmprestados() {
        return livrosEmprestados.stream();
    }

    public List<LivrosEmprestados> getLivrosEmprestados() {
        return livrosEmprestados;
    }

    public void setLivrosEmprestados(List<LivrosEmprestados> livrosEmprestados) {
        this.livrosEmprestados = livrosEmprestados;
    }

    public Stream<Livro> getStreamLivros() {
        return livros.stream();
    }

    public Stream<Usuario> getStreamUsuarios() {
        return usuarios.stream();
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
}
