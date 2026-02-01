public class WRM {
    Patient dh;

    public WRM() {
        dh = new Patient(null, null, null, null, null, null);
        dh.next = dh;
        dh.prev = dh;
    }

    public void registerPatient(int id, String name, int age, String bloodgroup) {

        Patient newp= new Patient(id,name,age,bloodgroup,null,null);
        newp.prev=dh;
        newp.next=dh;
        dh.next=newp;
        dh.prev=newp;
        System.out.println("Success");
       
    }

    public void servePatient() {
        if (dh.next==dh){
            System.out.println("There is no patient ");
            return;
        }
        Patient one=dh.next;
        dh.next=one;
        one.next=dh;
        System.out.println("patient name : "+one.name);


    }

    public void showAllPatient() {
        if (dh.next==dh){
            return;
        }
        Patient current=dh.next;
        while(current!=dh){
            System.out.println("Id: "+ current.id + ", name: "+ current.name);
            current=current.next;

        }


    }

    public boolean canDoctorGoHome() {
        if (dh.next==dh){
            return true;
        }

        
        return false; }

    public void cancelAll() {
        if(dh.next !=dh && dh.prev!=dh){
            dh.next=dh;
            dh.prev=dh;
        }
        System.out.println("Success");
        
    }


    public void reverseTheLine() {
        if (dh.next == dh) {
            System.out.println("Nothing to reverse.");
            return;
        }

        Patient current = dh.next;
        Patient temp=null;
        while (current != dh) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        } 
        if(temp!=null){
            dh.next=temp.prev;
        }
        System.out.println(" reversed successfully.");
        }

}