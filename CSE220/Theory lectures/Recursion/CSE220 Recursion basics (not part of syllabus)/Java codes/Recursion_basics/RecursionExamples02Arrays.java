public class RecursionExamples02Arrays {

    // Example 06: FW printing of array elements
    public static void arrForwardPrinting(int i, int[] arr) {
        if (i == arr.length) return;
        else {
            System.out.print(arr[i] + " ");
            arrForwardPrinting(i + 1, arr);
        }
    }

    // Example 07: BW printing of array elements
    public static void arrBackwardPrinting(int i, int[] arr) {
        if (i == arr.length) return;
        else {
            arrBackwardPrinting(i + 1, arr);
            System.out.print(arr[i] + " ");
        }
    }

    // Example 08: Summation of array elements - ITERATIVE
    public static int arrSumIterative(int[] arr) {
        int total = 0;
        int i = 0;
        while (i < arr.length) {
            total += arr[i];
            i++;
        }
        return total;
    }

    // Example 08: Recursive sum using index
    public static int arrSum(int i, int[] arr) {
        if (i == arr.length - 1) {
            return arr[i];
        } else {
            return arr[i] + arrSum(i + 1, arr);
        }
    }

    // Example 08: Recursive sum with extra prints
    public static int arrSumWithPrint(int i, int[] arr) {
        if (i == arr.length - 1) {
            System.out.print(arr[i] + "=");
            return arr[i];
        } else {
            System.out.print(arr[i] + "+");
            return arr[i] + arrSumWithPrint(i + 1, arr);
        }
    }

    // Example 09: Multiplication of array elements - ITERATIVE
    public static int arrMulIterative(int[] arr) {
        int mulAns = 1;
        int i = 0;
        while (i < arr.length) {
            mulAns *= arr[i];
            i++;
        }
        return mulAns;
    }

    // Example 09: Recursive multiplication using index
    public static int arrMul(int i, int[] arr) {
        if (i == arr.length - 1) {
            return arr[i];
        } else {
            return arr[i] * arrMul(i + 1, arr);
        }
    }

    // Example 09: Recursive multiplication with extra prints
    public static int arrMulWithPrint(int i, int[] arr) {
        if (i == arr.length - 1) {
            System.out.print(arr[i] + "=");
            return arr[i];
        } else {
            System.out.print(arr[i] + "x");
            return arr[i] * arrMulWithPrint(i + 1, arr);
        }
    }

    // Example 10: Weird sum: add even, subtract odd
    public static int arrWeirdSum(int i, int[] arr) {
        if (i == arr.length - 1) {
            return evenOdd(arr[i]);
        } else {
            return evenOdd(arr[i]) + arrWeirdSum(i + 1, arr);
        }
    }

    public static int evenOdd(int n) {
        if (n % 2 == 1) {
            System.out.print("-" + n);
            return -n;
        } else {
            System.out.print("+" + n);
            return n;
        }
    }

    public static void main(String[] args) {
        // Example 06
        System.out.println("Example 06: FW Printing (loop)");
        int[] arr1D = {12, 44, 6, 57, 69, 87, 5, 3};
        for (int i = 0; i < arr1D.length; i++) {
            System.out.print(arr1D[i] + " ");
        }
        System.out.println("\nExample 06: FW Printing (recursion)");
        arrForwardPrinting(0, arr1D);

        // Example 07
        System.out.println("\n\nExample 07: BW Printing (recursion)");
        arrBackwardPrinting(0, arr1D);

        // Example 08
        System.out.println("\n\nExample 08: Sum (loop)");
        int[] arrSum1 = {1, 2, 10, 20};
        System.out.println(arrSumIterative(arrSum1));

        System.out.println("Example 08: Sum (recursion with index)");
        int[] arrSum3 = {1, 4, 6, 5, 9, 3};
        System.out.println(arrSum(0, arrSum3));

        System.out.println("Example 08: Sum (recursion with prints)");
        int[] arrSum4 = {1, 4, 6, 5, 9, 3};
        int sum = arrSumWithPrint(0, arrSum4);
        System.out.println(sum);

        // Example 09
        System.out.println("\nExample 09: Multiplication (loop)");
        int[] arrMul1 = {1, 4, 6, 2};
        System.out.println(arrMulIterative(arrMul1));

        System.out.println("Example 09: Multiplication (recursion)");
        System.out.println(arrMul(0, arrMul1));

        System.out.println("Example 09: Multiplication (recursion with prints)");
        int mul = arrMulWithPrint(0, arrMul1);
        System.out.println(mul);

        // Example 10
        System.out.println("\nExample 10: Weird sum");
        int[] weirdArr = {1, 4, 6, 5, 9, 2};
        int weirdSum = arrWeirdSum(0, weirdArr);
        System.out.println("=" + weirdSum);
    }
}
