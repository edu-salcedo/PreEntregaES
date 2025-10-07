package controller;

import model.Product;
import service.ProductService;
import view.ProductView;

import java.util.List;
import java.util.Scanner;

public class ProductController {
    Scanner sc= new Scanner(System.in);
    ProductService service = new ProductService();
    ProductView productView= new ProductView();
    List <Product>allProducts;
    Product product;
    String nameImput;

    public int showMenu(){
        return productView.menu();
    }
    public  void showALLProducts(){
        allProducts= service.getAll();
        if (allProducts.isEmpty()){
            System.out.println("no hay productos" );
            return;
        }
        for(Product pro:allProducts){
            System.out.println(pro.toString());
        }
        productView.pause();
    }

    public void createProduct(){
        double price;
        nameImput=productView.imputName();
        price=productView.ImputPrice();
        //el service.crear retorna un boolean
        if(service.create(new Product(nameImput,price))){
            System.out.println("se agrego el producto");
        }
        else{
            System.out.println("no se pudo agregar el producto");
        }
        productView.pause();
    }

    public void showProduct(){

        if(searchProduct()!=null) {
            System.out.println("el produto es : " + product.toString());
        }
        else {
            System.out.println("no se encontro el producto");
        }
        productView.pause();
    }

    public void updateProduct(){

        if(searchProduct()!=null) {
            System.out.println("ingrese el nuevo nombre");
            nameImput = sc.nextLine();
            product.setName(nameImput);
            service.update(product);
        }
        else {
            System.out.println("no se encontro el producto");
        }
        productView.pause();
    }

    public void deleteProduct(){
        product=searchProduct();
        if(product!=null) {
           if(service.delete(product)){
               productView.showMessage("se elimino el producto");
           }
           else {
               productView.showMessage("no se pudo eliminar el producto");
           }
        }
        else {
           productView.showMessage("no se encontro el producto");
        }
        productView.pause();
    }
    public Product searchProduct(){
        nameImput = productView.imputName();
        product=service.getProduct(nameImput);
        if (product!=null)
        {
            return product;
        }
        return null;
    }


}
