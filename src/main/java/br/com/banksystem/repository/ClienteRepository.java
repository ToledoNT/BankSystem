package br.com.banksystem.repository;

import br.com.banksystem.database.DatabaseConnection;
import br.com.banksystem.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class ClienteRepository {

public long salvar(Connection connection, Cliente cliente) throws SQLException {

    String sql = """
            INSERT INTO clientes (nome, cpf, email)
            VALUES (?, ?, ?)
            RETURNING id
            """;

    try (PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, cliente.getNome());
        statement.setString(2, cliente.getCpf());
        statement.setString(3, cliente.getEmail());

        try (ResultSet resultado = statement.executeQuery()) {

            if (resultado.next()) {
                return resultado.getLong("id");
            }
        }
    }

    throw new SQLException("Não foi possível obter o ID do cliente.");
}


    public Optional<Cliente> buscarPorCpf(String cpf) throws SQLException {

        String sql = "SELECT nome, cpf, email FROM clientes WHERE cpf = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, cpf);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {

                    Cliente cliente = new Cliente(
                            resultado.getString("nome"),
                            resultado.getString("cpf"),
                            resultado.getString("email")
                    );

                    return Optional.of(cliente);
                }
            }
        }

        return Optional.empty();
    }
}