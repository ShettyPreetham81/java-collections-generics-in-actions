import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iteratorexample {
    public static void main(String[] args) {

        //initialize a mutable ArrayList with initial value
        List<Integer> nums = new ArrayList<>(List.of(5, 12, 8, 21, 3));

        //1.print all ele
        for ( int n : nums) {
            System.err.print(n + " ");
        }
        System.out.println();

        //2. safely remove even numbers
        Iterator<Integer> it = nums.iterator();
        while (it.hasNext()) {
            if ( it.next() % 2 == 0){
                it.remove(); // prevent concurrent modification
            }
        }
        System.out.println(nums);
    }
}
