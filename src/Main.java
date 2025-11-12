public class Main {
    public static void main(String[] args) {
        ArrayManager arrayManager = new ArrayManager(25);
        arrayManager.displayArray();

        System.out.println();

        int number = 50;
        int result = arrayManager.findValueIndex(number);
        if (result != -1) {
            System.out.println("Liczba " + number + " znajduje się na indeksie: " + result);
        }

        System.out.println();

        int numberOfOdds = arrayManager.findOddNumbers();
        System.out.println("Razem nieparzystych: " + numberOfOdds);

        System.out.println();

        double average = arrayManager.calculateAverage();
        System.out.println("Średnia wszystkich elementów: " + average);
    }
}
