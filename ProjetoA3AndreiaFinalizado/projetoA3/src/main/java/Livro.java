public class Livro {
    private int id; // este campo será gerado pelo banco
    private String titulo;
    private String autor;
    private String tipo;
    private String usuarioCadastro;

    // Construtor sem ID - para cadastro
    public Livro(String titulo, String autor, String tipo, String usuarioCadastro) {
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.usuarioCadastro = usuarioCadastro;
    }

    // Construtor com ID - para consulta/listagem
    public Livro(int id, String titulo, String autor, String tipo, String usuarioCadastro) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.usuarioCadastro = usuarioCadastro;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getTipo() {
        return tipo;
    }

    public String getUsuarioCadastro() {
        return usuarioCadastro;
    }

    // Setters (opcional)
    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setUsuarioCadastro(String usuarioCadastro) {
        this.usuarioCadastro = usuarioCadastro;
    }
}
