public class BracuBus {
    int cap = 2;
    String rt;
    int passcount = 0;
    BracuStudent[] st;

    public BracuBus(String rt) {
        this.rt = rt;
        this.st = new BracuStudent[cap];
    }

    public BracuBus(String rt, int cap) {
        this.cap = cap;
        this.rt = rt;
        this.st = new BracuStudent[cap];
    }

    public void showDetails() {
        System.out.println("Bus Route: " + this.rt);
        System.out.println("Passenger Count: " + this.passcount + " (Max: " + this.cap + ")");
        System.out.print("Passengers on Board: ");
        if (passcount != 0) {
            for (int i = 0; i < this.passcount; i++) {
                System.out.print(st[i].name + " ");
            }
        }
        System.out.println();
    }

    public void board() {
        System.out.println("No passengers");
    }

    public void board(BracuStudent name) {
        if (this.passcount >= cap) {
            System.out.println("Bus is full!");
            return;
        }
        if (!name.buspass) {
            System.out.println("You don't have a bus pass!");
            return;
        }
        if (!name.home.equals(this.rt)) {
            System.out.println("You got on the wrong bus!");
            return;
        }
        st[this.passcount] = name;
        this.passcount++;
        System.out.println(name.name + " boarded the bus.");
    }

    public void board(BracuStudent name1, BracuStudent name2) {
        board(name1);
        board(name2);
    }
}

