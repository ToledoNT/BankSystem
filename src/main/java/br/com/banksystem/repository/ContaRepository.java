package br.com.banksystem.repository;

import br.com.banksystem.database.DatabaseConnection;
import br.com.banksystem.model.Cliente;
import br.com.banksystem.model.Conta;
import br.com.banksystem.model.ContaCorrente;
import br.com.banksystem.model.ContaPoupanca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContaRepository {

    public void salvar(Connection connection, Conta conta, long clienteId)
            throws SQLException {

        String sql = """
                INSERT INTO contas (numero, saldo, tipo, cliente_id)
                VALUES (?, ?, ?, ?)
                """;

        String tipo = conta instanceof ContaCorrente
                ? "CORRENTE"
                : "POUPANCA";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, conta.getNumero());
            statement.setDouble(2, conta.getSaldo());
            statement.setString(3, tipo);
            statement.setLong(4, clienteId);

            statement.executeUpdate();
        }
    }

    public void atualizarSaldo(Connection connection, int numero, double saldo)
            throws SQLException {

        String sql = "UPDATE contas SET saldo = ? WHERE numero = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, saldo);
            statement.setInt(2, numero);

            int linhas = statement.executeUpdate();

            if (linhas == 0) {
                throw new SQLException("Conta não encontrada para atualizar o saldo.");
            }
        }
    }

    public List<Conta> listarTodas() throws SQLException {

        List<Conta> contas = new ArrayList<>();

        String sql = """
                SELECT
                    contas.numero,
                    contas.saldo,
                    contas.tipo,
                    clientes.nome,
                    clientes.cpf,
                    clientes.email
                FROM contas
                INNER JOIN clientes ON contas.cliente_id = clientes.id
                ORDER BY contas.numero
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                Cliente cliente = new Cliente(
                        resultado.getString("nome"),
                        resultado.getString("cpf"),
                        resultado.getString("email")
                );

                int numero = resultado.getInt("numero");
                double saldo = resultado.getDouble("saldo");
                String tipo = resultado.getString("tipo");

                Conta conta;

                if ("CORRENTE".equals(tipo)) {
                    conta = new ContaCorrente(numero, cliente, saldo);
                } else {
                    conta = new ContaPoupanca(numero, cliente, saldo);
                }

                contas.add(conta);
            }
        }

        return contas;
    }
}