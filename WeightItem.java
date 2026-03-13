public class WeightItem extends  Item{
    private double pricek;
    private double weight;

    public WeightItem(String description, double pricek, double weight){
        super(description);
        this.pricek = pricek;
        this.weight = weight;
    }

    @Override
    public double value() {
        return weight * pricek;
    }

    public double getpricek(){
        return pricek;
    }

    public void setpricek(double pricek){
        this.pricek = pricek;
    }

    public double getWeight(){
        return weight;
    }

    public void setWeight(double pricek){
        this.weight = weight;
    }

    @Override
    public String toString() {
        return String.format("%-70s %6.2f ", getDescription() + " (" + weight + " x " + pricek + ")", value());
    }

}
