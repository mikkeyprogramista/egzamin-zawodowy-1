public class ArrayManager {
    private int size;
    private int[] array;

    public ArrayManager(int size) {
        this.size = size;
        this.array = new int[size];

        int max = 1000;
        int min = 1;

        for (int i = 0; i < size; i++) {
            array[i] = (int) ((Math.random() * (max - min)) + min);
        }
    }

    public void displayArray() {
        for (int i = 0; i < size; i++) {
            System.out.println(i + ": " + array[i]);
        }
    }

    public int findValueIndex(int value) {
        for (int i = 0; i < size; i++) {
            if (array[i] == value) {
                return i;
            }
        }

        return -1;
    }

    public int findOddNumbers() {
        int count = 0;
        for (int number : array) {
            if (number % 2 != 0) {
                System.out.println(number);
                count += 1;
            }
        }

        return count;
    }

    public double calculateAverage() {
        int sum = 0;
        for (int number : array) {
            sum += number;
        }

        return (double) sum / size;
    }
}
