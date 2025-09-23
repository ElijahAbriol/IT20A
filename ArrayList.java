
package PRELIM;

/**
 *
 * @author ASUS
 */
public class ArrayList {

    public static void main(String[] args) {

       ArrayList<String> fruits = new ArrayList();

        fruits.add("apple");
        fruits.add("banana");
        fruits.add("guava");
        fruits.add("coconut");
        fruits.add("santol");

        System.out.print(fruits.get(1));

        fruits.set(0, "Pineapple");

        System.out.println(fruits);

        System.out.println("Number of Elements: " + fruits.size());

        fruits.remove("banana");

        boolean empty = fruits.isEmpty();

        System.out.println("Is empty?:" + empty);

        System.out.println("\n Accessing ArrayList using loop" + "\n");

        for (int i=0; i<fruits.size(); i++) {
            System.out.print(fruits.get(i) + "\n");
            
        boolean hasGuava = fruits.contains("Guava". toLowerCase());
        
        System.out.println(hasGuava);
        }




    }
}
