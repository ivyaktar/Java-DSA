public class Ternerysearch {

    boolean binarySearch(int[] A, int l, int r, int item) {

        while (l <= r) {

            int mid1 = l + (r - l) / 3;
            int mid2 = r - (r - l) / 3;

            if (A[mid1] == item || A[mid2] == item) {
                return true;
            } else {
                if (item < A[mid1]) {
                    r = mid1 - 1;
                } else if (item > A[mid2]) {
                    l = mid2 + 1;
                } else {
                    l = mid1 + 1;
                    r = mid2 - 1;
                }
            }
        }

        return false;
    }
}
