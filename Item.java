public abstract class Item {
    private String description ;

    
    public Item (String description){
        this.description =  description;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public abstract double value();

    @Override
    public String toString() {
        return String.format("%-70s", description);
    }

}
