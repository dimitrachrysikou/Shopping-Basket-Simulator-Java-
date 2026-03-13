public class UnitItem extends Item {
    private double price;
 
    public UnitItem (String description, double price){
        super(description);
        this.price = price;
    }

    @Override
    public double value() {
        return price;
    }

    public  double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }

}

