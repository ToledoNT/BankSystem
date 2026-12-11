package br.com.banksystem;

import br.com.banksystem.service.BancoService;
import br.com.banksystem.util.Menu;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        try {

            BancoService bancoService = new BancoService();

            bancoService.carregarContas();

            Menu menu = new Menu(bancoService);

            menu.exibir();

        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco: " + e.getMessage());
        }
    }
}