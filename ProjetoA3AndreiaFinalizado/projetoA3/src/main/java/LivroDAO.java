import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LivroDAO {

    // Cadastra um novo livro
    public static void cadastraLivro(Livro l) throws Exception {
        String sql = "INSERT INTO tb_livro (titulo, autor, tipo, usuario_cadastro) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoBD.obtemConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, l.getTitulo());
            ps.setString(2, l.getAutor());
            ps.setString(3, l.getTipo());
            ps.setString(4, l.getUsuarioCadastro());
            ps.execute();
        }
    }

    // Verifica se o livro já existe no banco pelo título
    public static boolean existe(Livro l) throws Exception {
        String sql = "SELECT * FROM tb_livro WHERE titulo = ?";
        try (Connection conn = ConexaoBD.obtemConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, l.getTitulo());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Altera os dados do livro
    public static void alteraLivro(Livro l) throws Exception {
        String sql = "UPDATE tb_livro SET autor = ?, tipo = ? WHERE titulo = ?";
        try (Connection conn = ConexaoBD.obtemConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, l.getAutor());
            ps.setString(2, l.getTipo());
            ps.setString(3, l.getTitulo());
            ps.executeUpdate();
        }
    }

    // Remove o livro do banco
    public static void removeLivro(Livro l) throws Exception {
        String sql = "DELETE FROM tb_livro WHERE titulo = ?";
        try (Connection conn = ConexaoBD.obtemConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, l.getTitulo());
            ps.executeUpdate();
        }
    }

    // Consulta um livro e carrega autor e tipo
    public static boolean consultaLivro(Livro l) throws Exception {
        String sql = "SELECT * FROM tb_livro WHERE titulo = ?";
        try (Connection conn = ConexaoBD.obtemConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, l.getTitulo());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    l.setAutor(rs.getString("autor"));
                    l.setTipo(rs.getString("tipo"));
                    return true;
                } else {
                    return false;
                }
            }
        }
    }
}
    

