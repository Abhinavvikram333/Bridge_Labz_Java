public class Day_03_OddPositionElements {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        System.out.println("Elements at Odd Positions:");

        for(int i = 0; i < arr.length; i += 2) {
            System.out.println(arr[i]);
        }
    }
}
