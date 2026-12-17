class exception_prac {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;

            int result = a / b;

            int[] numbers = {10, 20, 30};
            System.out.println(numbers[5]);

        // } catch (Exception e)  { // this makes the rest unreachable, so order matters

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index!");
        }
    }
}