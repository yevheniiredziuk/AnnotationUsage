import annotation.Author;
import annotation.MethodInfo;

public class ArrayUtils {

    @Author(
            name = "Yevhenii",
            surname = "Redziuk"
    )
    @MethodInfo(
            name = "findMax",
            returnType = "int",
            description = "Finds the largest element in the array"
    )
    public int findMax(int[] array) {
        int max = array[0];
        for (int num : array) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }


    @Author(
            name = "Yevhenii",
            surname = "Redziuk"
    )
    @MethodInfo(
            name = "calculateAverage",
            returnType = "double",
            description = "Computes the average value of the array elements"
    )
    public double calculateAverage(double[] numbers) {
        double sum = 0;
        for (double num : numbers) {
            sum += num;
        }
        return sum / numbers.length;
    }

    public void helperMethod() {
        // This method is not annotated
    }
}
