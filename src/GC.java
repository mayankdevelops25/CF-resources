import java.lang.ref.WeakReference;

//learning garbage collection
public class GC {
    public static void main(String[] args) {
        //ye ek strong reference hai
        //Phone phone = new Phone("Apple", "16 Pro Max"); //System.out.println(phone);

        //ye ek weak reference hai
        WeakReference<Phone> phoneWeakReference = new WeakReference<>(new Phone("Apple", "16 pro max"));
        System.out.println(phoneWeakReference.get());
        //System.gc(); what this method does is that it tells jvm to collect garbage and since we have created a weak reference instead of printing 2 times it will print only once
        //prints after 10 seconds
        try{
            Thread.sleep(10000);
        } catch (Exception ignored){
        }
        System.out.println(phoneWeakReference.get());
    }
}

    class Phone{
        String brand;
        String model;

        public Phone(String brand, String model) {
            this.brand = brand;
            this.model = model;
        }

        @Override
        public String toString() {
            return "Phone{" +
                    "brand='" + brand + '\'' +
                    ", model='" + model + '\'' +
                    '}';
        }
    }
