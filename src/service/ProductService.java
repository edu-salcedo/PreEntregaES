package service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Product;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private List<Product> productList = new ArrayList<>();
    ObjectMapper mapper = new ObjectMapper();

    public ProductService(){
     setProducts();
    }
    public void setProducts(){
        try {
            InputStream productStream = ProductService.class.getResourceAsStream("/products.json");
            if (productStream == null) {
                System.out.println("Archivo no encontrado");
                return;
            }
            this.productList = mapper.readValue(productStream, new TypeReference<List<Product>>() {});

        } catch (IOException e) {
            System.out.println("no se pudo leer el archivo");
            e.printStackTrace();
        }
    }

    public boolean create(Product product){

        return productList.add(product);
    }

    public List<Product> getAll(){

        return productList;
    }

    public Product getProduct( int  id){
      for(Product product: productList){
          if (product.getId()==id)return product;
      }
      return null;
    }

    public List<Product> findByName(String name){
        List<Product> findProducts = new ArrayList<>();
        for(Product product: productList){
            if (product.getName().toLowerCase().contains(name)) {
                System.out.println("entro ");
                findProducts.add(product);
            }
        }
        return findProducts;
    }


    public void update(Product product){
        for(Product prod:productList){
            if (prod.getId()==product.getId()){
                prod.setName(product.getName());
                prod.setPrice(product.getPrice());
            }
        }
    }
    public boolean delete(Product product){

        return productList.removeIf(p->p.getId()==product.getId());
    }
}
