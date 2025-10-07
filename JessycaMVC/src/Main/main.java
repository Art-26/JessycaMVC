package Main;
import View.produtoView;
import Controller.ProdutoController;

public class main {

	public static void main(String[] args) {
		
		ProdutoController controller = new ProdutoController();
		produtoView view = new produtoView(controller);
		view.menu();

	}

}
