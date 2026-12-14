public class LivrosEmprestados {

    private Livro livro;
    private Usuario usuario;

    public LivrosEmprestados(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "Titulo: " + livro.getTitulo() + "\nAutor: " + livro.getAutor() + "\nPublicado em: " + livro.getAnoDePublicacao() + "\nUsuário: " + usuario.getNome() + "\n";
    }
}
