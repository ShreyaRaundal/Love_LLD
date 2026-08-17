import java.util.*;

class Product{
    String name;
    double price;


}

class Catalog{
    List<Product> p=new ArrayList<>();

    public String  findbyName(String name){
        return name;
    }
}

class Cart{
    List<Product> i=new ArrayList<>():
    public void addItem(Product product){
        i.add(product);
    }


    public void clearCard(){
        i.clear();

    }

    public double getTotal(){
        double total=0;

        for(Product product:i){
            total+=product;

        }
        return total;


    }
}

class Customer{
    String name;
    List<Cart> c=new ArrayList<>();

    public void checkout(){
        
    }
}