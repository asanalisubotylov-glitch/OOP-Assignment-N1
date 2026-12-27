public class SmartphoneTest {
    public static void main(String[] args) {
        Smartphone p = new Smartphone("Test", 100.0, 64, 5);
        check("normal: price is saved", p.getPrice()==100.0);

        Smartphone p2 = new Smartphone("Test2", 200.0, 128);
        check("normal: IDs are unique and increasing", p2.getId()==p.getId()+1);

        p.applyDiscount(50);
        check("normal: 50% discount gives 50.0", Math.abs(p.getPrice()-50.0)<0.001);

        PhoneShop s=new PhoneShop(3);
        s.add(new Smartphone("A", 100.0, 64, 1));
        s.add(new Smartphone("B", 300.0, 64, 1));
        check("normal: average price is 200", Math.abs(s.averagePrice()-200.0)<0.001);

        check("boundary: price 0.01 is accepted",
                new Smartphone("Tiny", 0.01, 1).getPrice()==0.01);

        check("boundary: storage 1 GB is accepted",
                new Smartphone("Min", 10.0, 1).getStorageGB()==1);

        check("boundary: quantity 0 means not available",
                !new Smartphone("Zero", 5.0, 64, 0).isAvailable());

        check("boundary: price 1000 is premium",
                new Smartphone("Edge", 1000.0, 64).isPremium());

        PhoneShop small = new PhoneShop(1);
        small.add(new Smartphone("X", 1.0, 1));
        check("boundary: add to full shop returns false",
                !small.add(new Smartphone("Y", 1.0, 1)));

        check("boundary: average price of empty shop is 0",
                new PhoneShop(2).averagePrice()==0);


        try {
            new Smartphone("Bad", 0, 64);
            check("invalid: price 0 is rejected", false);
        } catch (IllegalArgumentException e){
            check("invalid: price 0 is rejected", true);
        }

        try {
            new Smartphone("", 5.0, 64);
            check("invalid: empty model is rejected", false);
        } catch (IllegalArgumentException e){
            check("invalid: empty model is rejected", true);
        }

        try {
            new Smartphone("Neg", 5.0, 64, -1);
            check("invalid: negative quantity is rejected",false);
        } catch (IllegalArgumentException e){
            check("invalid: negative quantity is rejected", true);
        }

        try {
            new Smartphone("NoMem", 5.0, 0);
            check("invalid: storage 0 is rejected", false);
        } catch (IllegalArgumentException e){
            check("invalid: storage 0 is rejected", true);
        }
    }

    static void check(String name, boolean ok){
        System.out.println((ok ? "PASS: " : "FAIL: ")+name);
    }
}