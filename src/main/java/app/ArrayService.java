package app;

public class ArrayService {

    public int[] generateArrayBySize(int size) {
        if (size < 0) {
            throw new IncorrectSizeException("Die Größe darf nicht negativ sein. Der übergebene Wert war - " + size);
        }
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = i + 1;
        }
            return result;
    }
}
