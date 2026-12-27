
public class PhoneShop {
    private Smartphone[] phones;
    private int count;

    public PhoneShop(int capacity){
        if(capacity<=0){
            throw new IllegalArgumentException("Capacity must be positive");
        }
        phones=new Smartphone[capacity];
        count=0;
    }

    public int size(){return count;}
    public boolean isEmpty(){return count==0;}
    public boolean isFull(){return count==phones.length;}

    public boolean add(Smartphone phone){
        if (phone==null){
            throw new IllegalArgumentException("Smartphone must exist");
        }
        if (isFull()){
            return false;
        }
        phones[count]=phone;
        count++;
        return true;
    }

    public boolean remove(int id){
        for(int i=0; i<count; i++){
            if(phones[i].getId()==id){
                for(int j=i; j<count-1; j++){
                    phones[j]=phones[j+1];
                }
                phones[count-1]=null;
                count--;
                return true;
            }
        }
        return false;
    }

    public Smartphone findById(int id){
        for(int i=0; i<count; i++){
            if(phones[i].getId()==id){
                return phones[i];
            }
        }
        return null;
    }

    public Smartphone[] searchByModel(String part){
        if(part==null){
            throw new IllegalArgumentException("Search text must not be null");
        }
        String needle=part.toLowerCase();
        int found=0;
        for(int i=0; i<count; i++){
            if(phones[i].getModel().toLowerCase().contains(needle)) found++;
        }
        Smartphone[] result=new Smartphone[found];
        int k = 0;
        for (int i=0; i<count; i++){
            if (phones[i].getModel().toLowerCase().contains(needle)){
                result[k++]=phones[i];
            }
        }
        return result;
    }

    public double averagePrice(){
        if(isEmpty()) return 0;
        double sum=0;
        for(int i=0; i<count; i++) sum+=phones[i].getPrice();
        return sum/count;
    }

    public double totalValue(){
        double sum=0;
        for(int i=0; i<count; i++) sum+=phones[i].getTotalValue();
        return sum;
    }

    public Smartphone[] getAvailable(){
        int found=0;
        for (int i=0; i<count; i++){
            if (phones[i].isAvailable())found++;
        }
        Smartphone[] result=new Smartphone[found];
        int k=0;
        for(int i=0; i<count; i++){
            if(phones[i].isAvailable()) result[k++]=phones[i];
        }
        return result;
    }

    public Smartphone[] getPremium(){
        int found=0;
        for(int i=0; i<count; i++){
            if (phones[i].isPremium()) found++;
        }
        Smartphone[] result=new Smartphone[found];
        int k=0;
        for(int i=0; i<count; i++){
            if(phones[i].isPremium()) result[k++]=phones[i];
        }
        return result;
    }

    public Smartphone mostExpensive(){
        if(isEmpty()) return null;
        Smartphone best=phones[0];
        for(int i=0; i<count; i++){
            if(phones[i].getPrice()>best.getPrice()) best=phones[i];
        }
        return best;
    }

    public void printAll(){
        if(isEmpty()){
            System.out.println("  (shop is empty)");
            return;
        }
        for (int i=0; i<count; i++){
            System.out.println("  "+phones[i]);
        }
    }


}
