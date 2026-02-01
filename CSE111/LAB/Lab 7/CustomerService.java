public class CustomerService {
    private int cap;
    private int front;
    private int end;
    private int len;
    private String[] q;


    public CustomerService(int c) {
        this.cap = c;
        this.q = new String[cap];
        this.front = 0;
        this.end = -1;
        this.len = 0;
    }
    public void serveCustomer() {
        if (len == 0) {
            System.out.println("No customers to serve");
            return;
        }
        
        String customer = q[front];
        front = (front + 1) % cap;
        len--;
        System.out.println("Serving " + customer);
    }
    public void addCustomer(String name) {
        if (len < cap) {
            end = (end + 1) % cap;
            q[end] = name;
            len++;
            System.out.println("Added: " + name);
        } else {
            System.out.println("Queue is full. Cannot add " + name);
        }
    }

   
}