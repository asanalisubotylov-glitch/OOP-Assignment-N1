public class Smartphone {
    private static int nextId = 1;

    private final int id;
    private String model;
    private double price;
    private int storageGB;
    private int quantity;
    private boolean discounted;

    public Smartphone(String model, double price, int storageGB, int quantity){
        setModel(model);
        setPrice(price);
        setStorageGB(storageGB);
        setQuantity(quantity);
        this.discounted = false;
        this.id = nextId++;
    }
    public Smartphone(String model, double price, int storageGB){
        this(model,price,storageGB,0);
    }
    public int getId(){return id;}
    public String getModel(){return model;}
    public double getPrice(){return price;}
    public int getStorageGB(){return storageGB;}
    public int getQuantity(){return quantity;}
    public boolean isDiscounted(){return discounted;}

    public void setModel(String model) {
        if (model==null||model.trim().isEmpty()){
            throw new IllegalArgumentException("Model must not be empty");
        }
        this.model=model.trim();
    }

    public void setPrice(double price){
        if(price<=0){
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price=price;
    }

    public void setStorageGB(int storageGB){
        if(storageGB<=0){
            throw new IllegalArgumentException("Storage must be positive");
        }
        this.storageGB=storageGB;
    }
    public void setQuantity(int quantity){
        if (quantity<0){
            throw new IllegalArgumentException("Quantity must not be negative");
        }
        this.quantity=quantity;
    }

    public boolean isAvailable(){
        return quantity>0;
    }
    public void applyDiscount(double percent){
        if (percent<=0 || percent>=100){
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        price=price*(1-percent/100);
        discounted=true;
    }

    public boolean sell(int amount){
        if (amount<=0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        if(amount>quantity){
            return false;
        }
        quantity-=amount;
        return true;
    }

    public void restock(int amount){
        if(amount<=0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        quantity+= amount;
    }

    public boolean isPremium(){
        return price>=1000;
    }

    public double getTotalValue(){
        return price*quantity;
    }

    @Override
    public String toString() {
        return "Smartphone{" +
                "id=" + id +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", storageGB=" + storageGB +
                ", quantity=" + quantity +
                ", discounted=" + discounted +
                '}';
    }
}
