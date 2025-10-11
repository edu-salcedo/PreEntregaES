import controller.ProductController;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductController productController= new ProductController();
        int op;
        do {
            op=productController.showMenu();
            switch (op){
                case 1:productController.showALLProducts();
                    break;
                case 2:productController.createProduct();
                    break;
                case 3:productController.showFindProducts();
                    break;
                case 4:productController.updateProduct();
                    break;
                case 5:productController.deleteProduct();
                    break;

            }

        }while(op!=6);
    }
}