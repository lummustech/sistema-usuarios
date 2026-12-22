package org.sistema;

import org.sistema.model.Usuario;
import org.sistema.services.CartaoService;
import org.sistema.services.UsuarioService;

public class Main {
    static void main() {

        // CRIAÇÃO DE USÁRIOS E TESTES DE CADASTROS
       // System.out.println("\nTestes de cadastro:");
       // System.out.println("----------------------------------------------------");

        Usuario ana = new Usuario("Ana", 16, "00421134465");
        Usuario cris = new Usuario("Cris", 22, "00011122212");
        Usuario paulo = new Usuario("paulo", 19, "002223321112");

        UsuarioService usuarioService = new UsuarioService();

        //System.out.println(usuarioService.cadastrarUsuario(ana));
       // System.out.println(usuarioService.cadastrarUsuario(cris));
       // System.out.println(usuarioService.cadastrarUsuario(paulo));

        Usuario semNome = new Usuario("", 20, "12345678901");
        Usuario idadeInvalida = new Usuario("Teste", 200, "12345678901");
        Usuario cpfCurto = new Usuario("Teste", 30, "123");

        // System.out.println(usuarioService.cadastrarUsuario(semNome));
       // System.out.println(usuarioService.cadastrarUsuario(idadeInvalida));
       // System.out.println(usuarioService.cadastrarUsuario(cpfCurto));

        Usuario cpfRepetido = new Usuario("Teste", 30, "00421134465");
        Usuario idadeNaoPermitida = new Usuario("Teste", 4, "00421134465");

       // System.out.println(usuarioService.cadastrarUsuario(cpfRepetido));
       // System.out.println(usuarioService.cadastrarUsuario(idadeNaoPermitida));

       // System.out.println("\n----------------------------------------------------");

        // LISTAR USUARIOS CADASTRADOS
        usuarioService.listarUsuario();

        // FILTRAR POR USUARIOS MAIORES DE IDADE
        usuarioService.filtrarMaiorIdade();

        //Em Main.java, criar cartões para alguns usuários já cadastrados (não necessariamente todos)
        // e exibir o resultado no console.

        //TESTES DE CADASTRO DE CARTÕES.

        CartaoService cartaoService = new CartaoService();

       // System.out.println("\nTestes de criar cartões:");
      //  System.out.println("----------------------------------------------------");

        cartaoService.criarCartao(cris, "infantil");
        cartaoService.criarCartao(cris, "comum");
        cartaoService.criarCartao(cris, "idoso");
        cartaoService.criarCartao(cris, "Estudante");
        cartaoService.criarCartao(cris, "EstuDante");
        cartaoService.criarCartao(cris, "livre acesso");

       // System.out.println("----------------------------------------------------");

        cartaoService.listarCartoesUsuario(cris);

      //  System.out.println("----------------------------------------------------");

        Usuario estudanteApto = new Usuario("Bia", 16, "11111111111");
        Usuario estudanteJovem = new Usuario("Leo", 13, "22222222222");

        cartaoService.criarCartao(estudanteApto, "estudante");    
        cartaoService.criarCartao(estudanteApto, "estudante");    
        cartaoService.criarCartao(estudanteJovem, "estudante");   
        cartaoService.criarCartao(cris, "estudante");

        System.out.println("\nTestes de cartão infantil:");
        System.out.println("----------------------------------------------------");

        Usuario infantilApto = new Usuario("Raul", 8, "09098878765");

        cartaoService.criarCartao(infantilApto, "Infantil");
        cartaoService.criarCartao(infantilApto, "Infantil");

    }
    
    
}
