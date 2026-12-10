
package br.com.banksystem;

import br.com.banksystem.service.BancoService;
import br.com.banksystem.util.Menu;

public class Main {

    public static void main(String[] args) {

        BancoService bancoService = new BancoService();

        Menu menu = new Menu(bancoService);

        menu.exibir();
    }
}