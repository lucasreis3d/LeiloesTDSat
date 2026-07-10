/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    public void cadastrarProduto (ProdutosDTO produto){
        
        conn = new conectaDAO().connectDB();

try {

    String sql = "INSERT INTO produtos(nome, valor, status) VALUES (?,?,?)";

    prep = conn.prepareStatement(sql);

    prep.setString(1, produto.getNome());
    prep.setInt(2, produto.getValor());
    prep.setString(3, produto.getStatus());

    int linhas = prep.executeUpdate();

System.out.println("Linhas inseridas: " + linhas);
    

    JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");

} catch (Exception erro) {

    JOptionPane.showMessageDialog(null, "Erro ao cadastrar produto: " + erro.getMessage());

}
        
    }
    
    public ArrayList<ProdutosDTO> listarProdutos(){
    
         listagem.clear();
         
    conn = new conectaDAO().connectDB();

    String sql = "SELECT * FROM produtos WHERE status='A Venda'";

    try {

        prep = conn.prepareStatement(sql);

        resultset = prep.executeQuery();

        while(resultset.next()){

            ProdutosDTO produto = new ProdutosDTO();

            produto.setId(resultset.getInt("id"));
            produto.setNome(resultset.getString("nome"));
            produto.setValor(resultset.getInt("valor"));
            produto.setStatus(resultset.getString("status"));

            listagem.add(produto);

        }

    } catch (Exception erro){

        JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos: " + erro.getMessage());

    }

    return listagem;

}
 public void venderProduto(int id) {

    String sql = "UPDATE produtos SET status = ? WHERE id = ?";

    try {

        Connection conn = new conectaDAO().connectDB();

        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setString(1, "Vendido");
        pstm.setInt(2, id);

        pstm.executeUpdate();

        JOptionPane.showMessageDialog(null, "Produto vendido com sucesso!");

        pstm.close();
        conn.close();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null, "Erro ao vender produto: " + e.getMessage());

    }

}   
  public ArrayList<ProdutosDTO> listarProdutosVendidos() {

    ArrayList<ProdutosDTO> lista = new ArrayList<>();

    String sql = "SELECT * FROM produtos WHERE status='Vendido'";

    try {

        Connection conn = new conectaDAO().connectDB();

        PreparedStatement pstm = conn.prepareStatement(sql);

        ResultSet rs = pstm.executeQuery();

        while (rs.next()) {

            ProdutosDTO obj = new ProdutosDTO();

            obj.setId(rs.getInt("id"));
            obj.setNome(rs.getString("nome"));
            obj.setValor(rs.getInt("valor"));
            obj.setStatus(rs.getString("status"));

            lista.add(obj);

        }

        rs.close();
        pstm.close();
        conn.close();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null, "Erro ao listar produtos vendidos.");

    }

    return lista;

}  
    
        
}

