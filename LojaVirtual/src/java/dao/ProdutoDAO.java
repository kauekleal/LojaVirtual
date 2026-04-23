/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Produto;

public class ProdutoDAO {
    private String url = "jdbc:mysql://localhost:3306/loja?useTimezone=true&serverTimezone=America/Sao_Paulo";
    private String usuario = "root";
    private String senha = "SenhaBanco";

    public Produto buscarPorId(int id) {
        Produto produto = null;
        

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, usuario, senha);

            String sql = "SELECT * FROM produto WHERE id = ?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                produto = new Produto();
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setDescricao(rs.getString("descricao"));
                produto.setPreco(rs.getDouble("preco"));
            }

            rs.close();
            stmt.close();
            conn.close();

        }catch (Exception e){
           throw new RuntimeException(e);
        }
        return produto;
    }
}
