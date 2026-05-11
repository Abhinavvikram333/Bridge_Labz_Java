class CommandLineSum {

    public static void main(String[] args) {

        int sum = 0;
        int invalidCount = 0;

        for(String value : args) {

            try {
                sum += Integer.parseInt(value);
            } catch(NumberFormatException e) {
                invalidCount++;
            }
        }

        System.out.println("Sum = " + sum);
        System.out.println("Invalid Integers = " + invalidCount);
    }
}