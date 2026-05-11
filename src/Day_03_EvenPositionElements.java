public class Day_03_EvenPositionElements {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        System.out.println("Elements at Even Positions:");

        for(int i = 1; i < arr.length; i += 2) {
            System.out.println(arr[i]);
        }
    }
}
