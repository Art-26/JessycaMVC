package Controller;
import java.util.*;
import Model.Produto;

public class ProdutoController {
	private List<Produto> produtos;
	private int id = 1;
	Scanner scanner = new Scanner(System.in);
	
	public ProdutoController() {
		this.produtos = new ArrayList<>();
	}
	
	//Aqui adicionaremos o nosso produto
	public void adicionarProduto() {
		try {
		System.out.println("---- ADICIONAR PRODUTOS ----");
		System.out.print("Digite o nome do produto: ");
		String nome = scanner.nextLine();
		System.out.print("Digite o preço do produto: ");
		double preco = scanner.nextDouble();
		scanner.nextLine();
		if (preco < 0) {
			System.out.println("O preço nao pode ser negativo.");
			return;
		}
		System.out.print("Digite a quantidade do produto: ");
		int quantidade = scanner.nextInt();
		scanner.nextLine();
		if (quantidade < 0) {
			System.out.println("A quantidade nao pode ser negativa.");
			return;
		}
		
		Produto produto = new Produto(id, nome, preco, quantidade);
		produtos.add(produto);
		id++;
		System.out.println("Produto adicionado com sucesso!");
		
		} catch (InputMismatchException e) {
			System.out.println("Erro: Digite um valor numérico valido.");
			scanner.nextLine();
		} catch (IllegalArgumentException e) {
			System.out.println("Erro na validação dos argumentos");
			scanner.nextLine();
		} catch (Exception e) {
			System.out.println("Erro ao adicionar produto: " + e.getMessage());
			scanner.nextLine();
		}
		
	}
	
	// Aqui nós exibiremos o nosso produto
	public void listarProdutos() {
		try {
		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado.");
			return;
		}
		System.out.println("--- LISTA DE PRODUTOS ---");
		for (Produto produto : produtos) {
			System.out.println("ID: " + produto.getId() + " -- Nome: " + produto.getNome() + " -- Preço: " + produto.getPreco() + " -- Quantidade: " + produto.getQuantidade());
		}
		} catch (Exception e) {
			System.out.println("Erro ao listar os produtos: " + e.getMessage());
		}
	}
	
	//aqui poderemos editar os nosso produtos
	public void editarProduto() {
		try {
		System.out.println("--- EDITAR PRODUTO ---");
		System.out.println("ID do produto que deseja editar (deve ser número inteiro): ");
		int id = scanner.nextInt();
		if (id < 0) {
			System.out.println("O ID nao pode ser negativo.");
			return;
		}
		scanner.nextLine();
		Produto produto = obterProdutoPeloId(id);
		if (produto != null) {
			System.out.print("Digite o novo nome do produto: ");
			String nome = scanner.nextLine();
			System.out.print("Digite o novo preço do produto: ");
			double preco = scanner.nextDouble();
			if (preco < 0) {
				System.out.println("O preco nao pode ser negativo.");
				return;
			}
			scanner.nextLine();
			System.out.print("Digite a nova quantidade do produto: ");
			int quantidade = scanner.nextInt();
			if (quantidade < 0) {
				System.out.println("A quantidade nao pode ser negativa.");
				return;
			}
			scanner.nextLine();
			produto.setNome(nome);
			produto.setPreco(preco);
			produto.setQuantidade(quantidade);
			System.out.println("Produto editado com sucesso!");
		} else {
			System.out.println("Produto com ID " + id + " nao encontrado.");
		}
		
		}  catch (InputMismatchException e) {
			System.out.println("Erro: Digite um valor numérico valido.");
			scanner.nextLine();
		} catch (Exception e) {
			System.out.println("Erro ao editar produto: " + e.getMessage());
		} 
		
	}
		
		//aqui poderemos remover algum produto de nossa escolha
		public void removerProduto() {
			try {
			System.out.println("--- REMOVA UM PRODUTO ---");
			System.out.println("ID do produto que deseja remover (deve ser número inteiro): ");
			int id = scanner.nextInt();
			scanner.nextLine();
			if (id < 0) {
				System.out.println("O ID não pode ser negativo.");
				return;
			}
			Produto produto = obterProdutoPeloId(id);
			if (produto != null) {
				produtos.remove(produto);
				System.out.println("Produto removido com sucesso!");
			} else {
				System.out.println("Produto com ID " + id + " nao encontrado.");
			}
			} catch (Exception e) {
				System.out.println("Erro ao remover produto: " + e.getMessage());
			}
	}
		
		//Função para podermos obter o id de nosso produto
		public Produto obterProdutoPeloId(int id) {
			for (Produto produto : produtos) {
				if (produto.getId() == id) {
					return produto;
				}
			}
			return null;
		}
		
		//função para expormos a lista de produtos
		public List<Produto> getProdutos() {
			return produtos;
		}
	
}
