import java.util.ArrayList;

public class Basket {
    private ArrayList <Item> items;

    public Basket(){
        items = new ArrayList<>();
    }
    
    public void addItem(Item item){
        items.add(item);
    }

    public double totalValue(){
        double total = 0.0;

        for(Item item: items){
            total += item.value();
        }
        return total;
    }

    public void print(){
        double total = 0.0;
        System.out.println("---------------------------------------------------------");
        for(Item item: items){
            System.out.println(item);
            total += item.value();
        }
        System.out.println("---------------------------------------------------------");
        System.out.printf ("%-70s%6.2f" , "Total:", total);
        System.out.println("---------------------------------------------------------");
    }
}
