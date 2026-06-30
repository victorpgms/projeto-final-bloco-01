package loja_parafusos;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;

import loja_parafusos.controller.ProdutoController;
import loja_parafusos.model.Parafuso;
import loja_parafusos.model.Produto;

public class Menu {

	private static final Scanner teclado = new Scanner(System.in);
	private static final ProdutoController produtoController = new ProdutoController();

	public static void main(String[] args) {

		int op = 0;

		// Criar dados de teste
		criarProdutosTeste();

		do {
			System.out.println("                                     ");
			System.out.println("     VIZANP - LOJA DE PARAFUSOS      ");
			System.out.println("                                     ");
			System.out.println("*************************************");
			System.out.println("                                     ");
			System.out.println("1 - Criar Produto                    ");
			System.out.println("2 - Listar Todos os produtos         ");
			System.out.println("3 - Buscar produto por ID            ");
			System.out.println("4 - Buscar produtos por nome         ");
			System.out.println("5 - Atualizar cadastro do produto    ");
			System.out.println("6 - Apagar Produto                   ");
			System.out.println("0 - Sair                             ");
			System.out.println("                                     ");
			System.out.println("*************************************");
			System.out.println("                                     ");
			System.out.println("Entre com a opção desejada:          ");

			
			try {

				op = teclado.nextInt();
				teclado.nextLine();
			} catch (InputMismatchException e) {
				op = -1;
				System.out.println("\n digite um número inteiro entre 0 e 6");
				teclado.nextLine();
			}

			switch (op) {
			case 1: {
				System.out.println("*************************************");
				System.out.println("CRIAR PRODUTO");
				System.out.println("*************************************");
				cadastrarProduto();
				keyPress();

				break;
			}

			case 2: {
				System.out.println("*************************************");
				System.out.println("LISTAR TODOS OS PRODUTOS");
				System.out.println("*************************************");
				listarProdutos();
				keyPress();

				break;
			}

			case 3: {
				System.out.println("*************************************");
				System.out.println("BUSCAR PRODUTO POR ID");
				System.out.println("*************************************");
				procurarProdutoPorId();
				keyPress();

				break;
			}

			case 4: {
				System.out.println("*************************************");
				System.out.println("BUSCAR PRODUTO POR NOME");
				System.out.println("*************************************");
				listarPorNome();
				keyPress();

				break;
			}

			case 5: {
				System.out.println("*************************************");
				System.out.println("ATUALIZAR CADASTRO DO PRODUTO");
				System.out.println("*************************************");
				atualizarProduto();
				keyPress();

				break;
			}

			case 6: {
				System.out.println("*************************************");
				System.out.println("APAGAR PRODUTO");
				System.out.println("*************************************");
				deletarProduto();
				keyPress();

				break;
			}

			case 0: {
				System.out.println("*************************************");
				System.out.println("SISTEMA FINALIZADO");
				System.out.println("*************************************");

				break;
			}

			default:
				System.out.println("*************************************");
				System.out.println("Comando inválido");
				System.out.println("*************************************");
				break;
			}

		} while (op != 0);

	}

	public static void keyPress() {
		System.out.println("\n\nPressione Enter para continuar...");
		teclado.nextLine();
	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto: Loja de parafusos - Vizanp");
		System.out.println("Desenvolvido por: Victor Pedro Gaspar");
		System.out.println("Objetivo: Desenvolver um sistema de comércio eletrônico com métodos CRUD");
		System.out.println("Conteúdos utilizados: Java, POO, Herança, Interface, Collections, Exceptions e CRUD");
		System.out.println("*********************************************************");
	}

	public static void criarProdutosTeste() {
		produtoController.cadastrar(
				new Parafuso(produtoController.gerarId(), 1, "Parafuso sextavado", 56, 2.50f, "Estruturas metálicas"));
		produtoController
				.cadastrar(new Parafuso(produtoController.gerarId(), 1, "Parafuso Philips", 120, 1.50f, "Móveis"));
	}

	public static void listarProdutos() {
		produtoController.listarTodos();
	}

	public static void cadastrarProduto() {

		System.out.println("Digite o nome do produto: ");
		// teclado.skip("\\R");
		String nome = teclado.nextLine();

		System.out.println("Digite o tipo do produto (1 - Parafusos | Outros em implementação): ");
		int tipo = teclado.nextInt();

		System.out.println("Digite a quantidade disponível: ");
		int quantidade = teclado.nextInt();

		System.out.println("Digite o preço do produto: ");
		float preco = teclado.nextFloat();
		teclado.nextLine();

		switch (tipo) {
		case 1 -> {
			System.out.println("Digite o uso do parafuso: ");
			String uso = teclado.nextLine();

			produtoController.cadastrar(new Parafuso(produtoController.gerarId(), tipo, nome, quantidade, preco, uso));

		}

		default -> System.out.println("Tipo de produto inválido");

		}

	}

	public static void procurarProdutoPorId() {
		System.out.println("Digite o ID do produto: ");
		int id = teclado.nextInt();
		teclado.nextLine();

		produtoController.procurarPorId(id);
	}

	public static void deletarProduto() {
		System.out.println("Digite o ID do produto: ");
		int id = teclado.nextInt();
		teclado.nextLine();

		Optional<Produto> produto = produtoController.buscarNaCollection(id);

		if (produto.isPresent()) {
			// confirmar exclusão
			System.out.printf("\nTem certeza que você deseja excluir o produto de ID %d? (S ou N)", id);
			String confirmacao = teclado.nextLine();

			if (confirmacao.equalsIgnoreCase("s")) {
				produtoController.deletar(id);
			} else {
				System.out.println("\nOperação cancelada!");
			}
		} else {
			System.out.println("\nO produto não foi localizado!");
		}

	}

	public static void atualizarProduto() {
		System.out.println("Digite o ID do produto: ");
		int id = teclado.nextInt();
		teclado.nextLine();

		Optional<Produto> produto = produtoController.buscarNaCollection(id);

		if (produto.isPresent()) {

			// Obtem os dados atualis do produto
			int tipo = produto.get().getTipo();
			String nome = produto.get().getNome();
			int quantidade = produto.get().getQuantidade();
			float preco = produto.get().getPreco();
			String entrada;


			// Atualiza o nome ou mantem o valor atual
			System.out.printf(
					"\nNome atual: %s\n" + "Digite o novo nome (Pressione ENTER para manter o valor atual): \n",
					nome);
			entrada = teclado.nextLine();

			nome = entrada.isEmpty() ? nome : entrada;

			// Atualiza quantidade
			System.out.printf(
					"\nQuantidade atual: %d\n"
							+ "Digite a quantidade atualizada (Pressione ENTER para manter o valor atual): \n",
					quantidade);
			entrada = teclado.nextLine();

			quantidade = entrada.isEmpty() ? quantidade : Integer.parseInt(entrada);

			// Atualiza o preço ou mantem o valor atual
			System.out.printf(
					"\nPreço atual: %.2f\n" + "Digite o novo valor (Pressione ENTER para manter o valor atual): \n",
					preco);
			entrada = teclado.nextLine();

			preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(",", "."));

			// Atualiza especificações
			switch (tipo) {
			case 1 -> {
				Parafuso parafuso = (Parafuso) produto.get();
				String uso = parafuso.getUso();

				// Atualiza o uso
				System.out.printf(
						"\nUso atual: %s\n" + "Digite o novo uso (Pressione ENTER para manter o valor atual): \n",
						uso);
				entrada = teclado.nextLine();

				uso = (entrada.isEmpty() ? uso : entrada);

				produtoController.atualizar(new Parafuso(id, tipo, nome, quantidade, preco, uso));
			}

			}

		} else

		{
			System.out.printf("\nO produto de ID %d não foi localizado!", id);
		}
	}

	public static void listarPorNome() {
		System.out.println("Digite o nome do produto: ");
		//teclado.skip("\\R");
		String nome = teclado.nextLine();

		produtoController.listarPorNome(nome);
	}

	
	
	
	
}
