public class ObjectCounter {

    static int count = 0;

    ObjectCounter() {
        count++;
    }

    public static void main(String[] args) {

        @SuppressWarnings("unused")
        ObjectCounter obj1 = new ObjectCounter();
        @SuppressWarnings("unused")
        ObjectCounter obj2 = new ObjectCounter();
        @SuppressWarnings("unused")
        ObjectCounter obj3 = new ObjectCounter();
        
        System.out.println("Total objects created: " + ObjectCounter.count);
    }
}
