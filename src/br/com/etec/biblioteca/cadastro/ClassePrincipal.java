package br.com.etec.biblioteca.cadastro;

import java.util.Scanner;

public class ClassePrincipal {

	public static void main(String[] args) {
		// MENU DO SISTEMA
		//Scanner = Input = Pegar valor
		Scanner dadosLivro_obj = new Scanner(System.in);
		int opcao_var;
		do{
			System.out.println(":::MENU DO SISTEMA:::");
			System.out.println("[1] Cadastrar livro");
			System.out.println("[2] Imprimir dados do livro");
			System.out.println("[0] Sair do sistema");
			
			System.out.println("\n\n\n");// pular 3 linhas
			System.out.println("Informorme a opção desejada:");
			
			//Passar o valor para a variável
			opcao_var = dadosLivro_obj.nextInt();
			switch(opcao_var){
			case 1:
				cadastrarLivro();
				objeto_livro.titulosAt = "Dom Casmurro";
				objeto_livro.autoresAt = "Machado de Assis";
			case 2:
				mostrarLivro();
			case 3:
			sair();
			default:
				System.out.println("Informe uma opção válida");
			break;
			}
		} while(opcao_var != 0);
		dadosLivro_obj.close();
			
		}
	//Metodo 1
	public static void cadastrarLivro(){
		System.out.println("Informe os dados do livro: ");
	}
	//Metodo 2
	public static void mostrarLivro(){
		System.out.println("O livro cadastrado é: ");
	}
	//Metodo 3
	public static void sair(){
		System.out.println("Saindo ");
	}
	//Metodo 4
	public static void outrasOpcoes(){
		System.out.println("Opção inválida ");
	}
	}

