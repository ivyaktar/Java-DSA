import java.util.*;

public class H_gpTrainSorter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = Integer.parseInt(sc.nextLine());

        List<String[]> trains = new ArrayList<>();
        List<String> names = new ArrayList<>();
        List<Integer> times = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            String line = sc.nextLine();

            // manually split by spaces (like input().split(" "))
            List<String> parts = new ArrayList<>();
            String word = "";
            for (int j = 0; j < line.length(); j++) {
                char ch = line.charAt(j);
                if (ch == ' ') {
                    if (!word.isEmpty()) {
                        parts.add(word);
                        word = "";
                    }
                } else {
                    word += ch;
                }
            }
            if (!word.isEmpty()) parts.add(word); // add last word

            String[] arr = parts.toArray(new String[0]);
            trains.add(arr);
            names.add(arr[0]);

            // Example: "00:30" is at arr[6]
            String timeStr = arr[6];
            int hh = Integer.parseInt(timeStr.substring(0, 2));
            int mm = Integer.parseInt(timeStr.substring(3, 5));
            times.add(hh * 60 + mm);
        }

        boolean swap = true;
        while (swap) {
            swap = false;
            for (int j = 0; j < N - 1; j++) {
                String A = names.get(j);
                String B = names.get(j + 1);
                boolean swapped = false;
                int r = Math.min(A.length(), B.length());

                for (int k = 0; k < r; k++) {
                    if (A.charAt(k) > B.charAt(k)) {
                        swapData(trains, names, times, j, j + 1);
                        swap = true;
                        swapped = true;
                        break;
                    } else if (A.charAt(k) < B.charAt(k)) {
                        swapped = true;
                        break;
                    }
                }

                if (!swapped) {
                    if (A.equals(B)) {
                        int timeA = times.get(j);
                        int timeB = times.get(j + 1);
                        if (timeA < timeB) {
                            swapData(trains, names, times, j, j + 1);
                            swap = true;
                        }
                    }
                }

                if (!swapped && A.length() > B.length()) {
                    swapData(trains, names, times, j, j + 1);
                    swap = true;
                }
            }
        }

        for (String[] t : trains) {
            System.out.println(String.join(" ", t));
        }

        sc.close();
    }

    // helper function to swap data between lists
    private static void swapData(List<String[]> trains, List<String> names, List<Integer> times, int a, int b) {
        String[] tempTrain = trains.get(a);
        trains.set(a, trains.get(b));
        trains.set(b, tempTrain);

        String tempName = names.get(a);
        names.set(a, names.get(b));
        names.set(b, tempName);

        int tempTime = times.get(a);
        times.set(a, times.get(b));
        times.set(b, tempTime);
    }
}
