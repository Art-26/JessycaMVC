package View;
import java.util.Scanner;

import Controller.ProdutoController;
import Model.Produto;

public class produtoView {
	private ProdutoController controller;
	Scanner scanner = new Scanner(System.in);
	
	public produtoView(ProdutoController controller) {
		this.controller = controller;
	}
	
	//menu principal que aparecerá para o usuário
	public void menu() {
		while (true) {
			System.out.println("\n----- MENU PRINCIPAL -----");
			System.out.println("1. Adicionar Produto");
			System.out.println("2. Listar Produtos");
			System.out.println("3. Atualizar Produto");
			System.out.println("4. Remover Produto");
			System.out.println("5. Sair");
			System.out.print("Escolha uma opção: ");
			int opcao = scanner.nextInt();
			scanner.nextLine();
			
			switch (opcao) {
				case 1:
					controller.adicionarProduto();
					break;
				case 2:
					controller.listarProdutos();
					break;
				case 3:
					controller.editarProduto();
					break;
				case 4:
					controller.removerProduto();
					break;
				case 5:
					System.out.println("Saindo do sistema...");
					scanner.close();
					return;
				default:
					System.out.println("Opção inserida é inválida. Tente novamente.");
			}
		}
	}
	
	
	
}
