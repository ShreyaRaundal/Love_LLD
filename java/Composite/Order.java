package Composite;

import java.util.ArrayList;

public class Order {
    String orderId;
    ArrayList<LineItem> items=new ArrayList<>();


    void addItem(String product,int qty,double price){
        items.add(new LineItem(product,qty,price));

    }

    public void removeItem(String product){
        items.remove(new LineItem(product));

    }

    double getTotal(){
        double total=0;

        for(LineItem item:items){
            total+=item.getSubTotal();
        }
        return total;
    }
    
}

class LineItem{
    String productName;
    int quantity;
    double unitPrice;

    LineItem(String ProductName){
        this.productName=ProductName;
    }

    LineItem(String productName,int quantity,double unitPrice){
        this.productName=productName;
        this.quantity=quantity;
        this.unitPrice=unitPrice;
    }



    double getSubTotal(){
        return quantity*unitPrice;
    }

    public static void main(String[] args){

        Order o=new Order();

        o.addItem("Mobile",1,50000);
        o.addItem("Laptop",2,70000);
        o.addItem("Bottle",3,80000);

        System.out.println(o.getTotal());

        
        

    }


}


