package com.petshop;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {

    public void inserir(Animal animal) {
        String sql = "INSERT INTO animais(nome, idade, tipo) VALUES(?,?,?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, animal.getNome());
            stmt.setInt(2, animal.getIdade());
            stmt.setString(3, animal instanceof Cachorro ? "cachorro" : "gato");

            stmt.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Animal consultar(int id) {
        String sql = "SELECT * FROM animais WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String tipo = rs.getString("tipo");
                String nome = rs.getString("nome");
                int idade = rs.getInt("idade");

                if ("cachorro".equals(tipo)) {
                    return new Cachorro(id, nome, idade);
                } else {
                    return new Gato(id, nome, idade);
                }
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return null;
    }

    public List<Animal> listarTodos() {
        List<Animal> lista = new ArrayList<>();
        String sql = "SELECT * FROM animais";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                int idade = rs.getInt("idade");
                String tipo = rs.getString("tipo");

                if ("cachorro".equals(tipo)) {
                    lista.add(new Cachorro(id, nome, idade));
                } else {
                    lista.add(new Gato(id, nome, idade));
                }
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return lista;
    }
}
