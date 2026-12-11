package br.com.banksystem.repository;

import br.com.banksystem.model.Transacao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class TransacaoRepository {

    public void salvar(Connection connection, Transacao transacao,
                       int numeroConta) throws SQLException {

        String sql = """
                INSERT INTO transacoes
                (tipo, valor, data_hora, conta_origem_id, conta_destino_id)
                SELECT ?, ?, ?, id, NULL
                FROM contas
                WHERE numero = ?
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, transacao.getTipo());
            statement.setDouble(2, transacao.getValor());
            statement.setTimestamp(3, Timestamp.valueOf(transacao.getData()));
            statement.setInt(4, numeroConta);

            int linhas = statement.executeUpdate();

            if (linhas == 0) {
                throw new SQLException("Conta não encontrada para registrar a transação.");
            }
        }
    }

    public void salvarTransferencia(Connection connection, Transacao transacao,
                                    int origem, int destino) throws SQLException {

        String sql = """
                INSERT INTO transacoes
                (tipo, valor, data_hora, conta_origem_id, conta_destino_id)
                SELECT 'TRANSFERENCIA', ?, ?, origem.id, destino.id
                FROM contas origem, contas destino
                WHERE origem.numero = ?
                AND destino.numero = ?
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, transacao.getValor());
            statement.setTimestamp(2, Timestamp.valueOf(transacao.getData()));
            statement.setInt(3, origem);
            statement.setInt(4, destino);

            int linhas = statement.executeUpdate();

            if (linhas == 0) {
                throw new SQLException("Não foi possível registrar a transferência.");
            }
        }
    }
}
