package loja_parafusos;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Menu {
	
	private static final Scanner teclado = new Scanner(System.in);


	public static void main(String[] args) {

		int op = 0;

		// Criar dados de teste

		do {
			System.out.println("                                     ");
			System.out.println("     VIZANP - LOJA DE PARAFUSOS      ");
			System.out.println("                                     ");
			System.out.println("*************************************");
			System.out.println("                                     ");
			System.out.println("1 - Criar Produto                    ");
			System.out.println("2 - Listar Todos os produtos         ");
			System.out.println("3 - Buscar produto por ID            ");
			System.out.println("4 - Atualizar cadastro do produto    ");
			System.out.println("5 - Apagar Produto                   ");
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
				System.out.println("\n digite um número inteiro entre 0 e 8");
				teclado.nextLine();
			}

			switch (op) {
			case 1: {
				System.out.println("*************************************");
				System.out.println("CRIAR PRODUTO");
				System.out.println("*************************************");
				//cadastrarConta();
				keyPress();

				break;
			}

			case 2: {
				System.out.println("*************************************");
				System.out.println("LISTAR TODOS OS PRODUTOS");
				System.out.println("*************************************");
				//listarContas();
				keyPress();

				break;
			}

			case 3: {
				System.out.println("*************************************");
				System.out.println("BUSCAR PRODUTO POR ID");
				System.out.println("*************************************");
				//procurarContaPorNumero();
				keyPress();

				break;
			}

			case 4: {
				System.out.println("*************************************");
				System.out.println("ATUALIZAR CADASTRO DO PRODUTO");
				System.out.println("*************************************");
				//atualizarConta();
				keyPress();

				break;
			}

			case 5: {
				System.out.println("*************************************");
				System.out.println("APAGAR PRODUTO");
				System.out.println("*************************************");
				//deletarConta();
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

}
