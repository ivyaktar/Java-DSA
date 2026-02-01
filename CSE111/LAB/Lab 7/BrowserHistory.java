public class BrowserHistory {
    private String[] h;
    private int i;
    private int counter;
    private int cap;

    public BrowserHistory(int c) {
        this.cap = c;
        this.h = new String[cap];
        this.i = -1;
        this.counter = 0;
    }

   

    public void showHistory() {
        if (counter == 0) {
            System.out.println("No web pages visited yet.");
        } else {
            System.out.println("Browser History:");
            for (int i = 0; i < counter; i++) {
                System.out.println(h[i]);
            }
        }
    }
    public void visitWeb(String url) {
        if (counter < cap) {
            i++;
            if (i >= cap) {
                // Shift elements left if we're going beyond capacity
                System.arraycopy(h, 1, h, 0, cap - 1);
                i = cap - 1;
            }
            h[i] = url;
            counter = Math.min(counter + 1, cap);
            System.out.println("Visited: " + url);
        } else {
            System.out.println("History is full. Cannot visit " + url + " web page.");
        }
    }
    public void back() {
        if (i > 0) {
            i--;
            counter--;
        } else {
            i = -1;
            counter = 0;
        }
    }
    public void currentWeb() {
        if (i >= 0 && i < counter) {
            System.out.println("Current web page: " + h[i]);
        } else {
            System.out.println("You have not visited any website yet!");
        }
    }

   
}