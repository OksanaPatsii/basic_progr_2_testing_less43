package app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayServiceTest {

    private ArrayService service;

    @BeforeEach
    public void setUp() {
        service = new ArrayService();
    }

    @Test
    public void checkIfArraySizeIsCorrect() {
        int expectedSize = 5;
        int[] result = service.generateArrayBySize(expectedSize);
        int actualSize = result.length;
        assertEquals(expectedSize, actualSize, "Die Methode hat ein Array mit falscher Größe zurückgegeben.");
    }

    @Test
    public void checkExceptionIfArraySizeNegative() {
        assertThrows(
                IncorrectSizeException.class,
                () -> service.generateArrayBySize(-5),
                "Die Methode hat nicht die erwartete Ausnahme ausgelöst, wenn die Arraygröße negativ war."
        );
    }

    @Test
    public void checkIfArrayIsNotNull() {
        int[] result = service.generateArrayBySize(5);
        assertNotNull(result, "Die Methode hat Null statt des erwarteten Arrays zurückgegeben.");
    }

    @Test
    public void checkIfArrayValueIsCorrect() {
        int size = 5;
        int[] result = service.generateArrayBySize(size);

        for (int i = 0; i < size; i++) {
            int expectedValue = i + 1;
            int actualValue = result[i];
            assertEquals(expectedValue, actualValue, "Die Methode hat ein ungültiges Array zurückgegeben.");
        }
    }
}