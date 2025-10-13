package controller;

import model.Product;
import service.ProductService;
import view.ProductView;

import java.util.List;
import java.util.Scanner;

public class ProductController {
    Scanner sc = new Scanner(System.in);
    ProductService service = new ProductService();
    ProductView productView = new ProductView();
    List<Product> allProducts;
    Product product;
    String nameImput;

    public int showMenu() {
        return productView.menu();
    }

    public void showALLProducts() {
        allProducts = service.getAll();
        productView.showFormat();
        if (allProducts.isEmpty()) {
            productView.showMessage("no hay productos");
            return;
        }
        for (Product pro : allProducts) {
            System.out.println(pro.toString());
        }
        productView.pause();
    }

    public void createProduct() {
        double price;
        nameImput = productView.inputName();
        price = productView.InputPrice();
        //el service.crear retorna un boolean
        if (service.create(new Product(nameImput, price))) {
            productView.showMessage("se agrego el producto");
        } else {
            productView.showMessage("no se pudo agregar el producto");
        }
        productView.pause();
    }

    public void showFindProducts() {
        nameImput = productView.inputName();
        allProducts = service.findByName(nameImput);
        productView.showFormat();
        System.out.println(allProducts.size());

        if (!allProducts.isEmpty()) {
            for (Product prod : allProducts) {
                productView.showMessage(prod.toString());
            }
        } else {
            productView.showMessage("no se encontro ningun producto");
        }
        productView.pause();
    }

    public void updateProduct() {
        product = searchProduct();
        if (product != null) {
            productView.showMessage("Porducto a editar......\n ");
            productView.showFormat();
            productView.showMessage(product.toString());
            productView.showMessage("\n \n ingrese el nuevo nombre : ");
            nameImput = sc.nextLine();
            product.setName(nameImput);
            service.update(product);
            productView.showMessage("\n se edito el producto \n");
        } else {
            productView.showMessage("no se encontro el producto");
        }
        productView.pause();
    }

    public void deleteProduct() {
        product = searchProduct();
        if (product != null) {
            productView.showMessage("\u001B[31mPorducto a eliminar!!!\u001B[0m");

            productView.showFormat();
            productView.showMessage(product.toString());

            if (productView.inputConfirmation().equals("y")) {
                service.delete(product);
                productView.showMessage("se elimino el producto");
            } else {
                productView.showMessage("no se pudo eliminar el producto");
            }
        } else {
            productView.showMessage("no se encontro el producto");
        }
        productView.pause();
    }

    public Product searchProduct() {
        int id;
        id = productView.inputId();
        product = service.getProduct(id);
        if (product != null) {
            return product;
        }
        return null;
    }

}