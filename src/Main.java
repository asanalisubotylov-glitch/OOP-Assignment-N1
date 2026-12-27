public class Main {
    static void printArray(Smartphone[] arr){
        if (arr.length==0){
            System.out.println("  (nothing found)");
        }
        for(int i=0;i< arr.length; i++){
            System.out.println("  "+arr[i]);
        }
    }

    public static void main(String[] args){
        System.out.println("Creating shop (capacity 4)");
        PhoneShop shop=new PhoneShop(4);

        System.out.println("Adding smartphones");
        Smartphone iphone=new Smartphone("iPhone 17 PRO MAX", 1200.0, 256, 5);
        Smartphone pixel=new Smartphone("Pixel 8", 700.0, 128);
        Smartphone galaxy=new Smartphone("Galaxy S24", 950.0, 128, 8);
        Smartphone redmi=new Smartphone("Redmi Note 13", 250.0, 64, 30);
        System.out.println("Add iPhone: "+shop.add(iphone));
        System.out.println("Add Pixel: "+shop.add(pixel));
        System.out.println("Add Galaxy: "+shop.add(galaxy));
        System.out.println("Add Redmi: "+shop.add(redmi));
        System.out.println("Add 5th phone (shop full): " + shop.add(new Smartphone("Nokia 3310", 40.0, 1,2)));
        System.out.println("\nAll smartphones");
        shop.printAll();

        System.out.println("\nStatistics");
        System.out.println("Size: "+shop.size()+", full: "+shop.isFull());
        System.out.println("Average price: "+shop.averagePrice());
        System.out.println("Total stock value: "+shop.totalValue());
        System.out.println("Most expensive: "+shop.mostExpensive());

        System.out.println("\nFilter: available (quantity>0)");
        printArray(shop.getAvailable());

        System.out.println("\nFilter: premium (price>=1000)");
        printArray(shop.getPremium());

        System.out.println("\nSearch");
        System.out.println("Find by id 2: "+ shop.findById(2));
        System.out.println("Find by id 99: "+shop.findById(99));
        System.out.println("Search 'pixel':");
        printArray(shop.searchByModel("pixel"));

        System.out.println("\nBehaviour methods");
        System.out.println("Pixel available? "+pixel.isAvailable());
        pixel.restock(7);
        System.out.println("After restock(7), available? "+pixel.isAvailable());
        System.out.println("Sell 3 Redmi: "+redmi.sell(3));
        System.out.println("Sell 100 Redmi: " + redmi.sell(100));
        System.out.println("iPhone premium? "+ iphone.isPremium());
        iphone.applyDiscount(20);
        System.out.println("iPhone after 20% discount: "+iphone);
        System.out.println("iPhone premium after discount? "+iphone.isPremium());
        System.out.println("iPhone total value: "+iphone.getTotalValue());
        galaxy.setPrice(899.99);
        System.out.println("Galaxy after setPrice: "+galaxy.getPrice());
        galaxy.setModel("Galaxy S24 Ultra");
        galaxy.setStorageGB(256);
        galaxy.setQuantity(10);
        System.out.println("Galaxy model: "+galaxy.getModel());
        System.out.println("Galaxy storage: "+galaxy.getStorageGB() + " GB");
        System.out.println("Galaxy quantity: "+galaxy.getQuantity());
        System.out.println("iPhone discounted? "+iphone.isDiscounted());

        System.out.println("\nRemoving");
        System.out.println("Remove id 2 "+shop.remove(2));
        System.out.println("Remove id 2 again: "+shop.remove(2));
        shop.printAll();

        System.out.println("\nValidation (invalid values)");
        try{
            new Smartphone("Bad", -10, 64);
        } catch(IllegalArgumentException e){
            System.out.println("Rejected: "+e.getMessage());
        }
        try{
            new Smartphone("  ", 100, 64);
        } catch(IllegalArgumentException e){
            System.out.println("Rejected: "+ e.getMessage());
        }
        try{
            redmi.applyDiscount(100);
        } catch(IllegalArgumentException e){
            System.out.println("Rejected: "+e.getMessage());
        }
        try{
            new PhoneShop(0);
        } catch(IllegalArgumentException e){
            System.out.println("Rejected: "+e.getMessage());
        }
        System.out.println("Program continues working");
    }
}
