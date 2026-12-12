package br.com.banksystem;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import br.com.banksystem.service.BancoService;
import br.com.banksystem.util.Menu;

public class Main {

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                SpringApplication.run(BankSystemApplication.class, args);

        BancoService bancoService = context.getBean(BancoService.class);

        Menu menu = new Menu(bancoService);
        menu.exibir();

        context.close();
    }
}