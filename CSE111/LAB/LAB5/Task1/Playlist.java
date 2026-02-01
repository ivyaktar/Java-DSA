public class Playlist {
    String name;
    Song start;
    public Playlist(String playname){

        this.name=playname;
        System.out.println(this.name+" created");
    }
    public void info(){
        int i=1;
        Song temp=start;
        System.out.println(this.name+" has the following songs: ");
        if(temp==null){
            System.out.println("No songs in "+this.name+".");

            return;
        }

        while(temp!=null){
            System.out.println ("Song - "+i);
            System.out.println ("Title: "+temp.songname+",  Artist: "+temp.singer+"\n Length: "+temp.duration);
            temp=temp.next;
            i++;
        }   

        
    }

    public void addSong(Song s){
        if(start == null) {
            start = s;
            System.out.println(s.songname + " added to " + this.name);
            return;
        }
        Song temp=start;
        while(temp.next!=null){
            temp=temp.next;
        } 
        temp.next=s;
        System.out.println(s.songname + " added to " + this.name);


    }
    public void addSong(Song s1,int index){
        int i=1;
        Song temp=start;

        

        if(index == 0){
            s1.next = start;
            start = s1;
            System.out.println(s1.songname + " added to " + this.name + ".");
            return;
        }
        

        while(i<index && temp!=null){
            temp=temp.next;
            i++;


        }
        if(temp==null){
            System.out.println("Cannot add song to Index "+index+".");
            return;
        }
        s1.next = temp.next;
        temp.next = s1;
        System.out.println(s1.songname + " added to " + this.name + ".");
        
    }
    public void playSong(String s){
        Song temp=start;
        while(!temp.songname.equals(s) && temp!=null){
            temp=temp.next;
        }
        if (temp!=null){

        System.out.println("Playing "+s+" by "+ temp.singer );}
        else{
            System.out.println(s+"not found in "+this.name);
        }


    }
    public void playSong(int idx){
        Song temp=start;
        int i=0;
        while(i<idx && temp!=null){
            temp=temp.next;
            i++;
        }
        if (temp!=null){

        System.out.println("Playing "+temp.songname+" by "+ temp.singer );}
        else{
            System.out.printf("Song at %d not found in %s \n",idx,this.name);
        }
        


    }
    public void deleteSong(String s){
        if(start == null) {
            System.out.println(s+" not found in "+this.name);
            return;
        }
        if(start.songname.equals(s)) {
            start = start.next;
            System.out.println(s+" deleted from "+this.name);
            return;
        }
        Song temp=start;
        while(!temp.next.songname.equals(s) && temp.next!=null){
            temp=temp.next;
        }
        if(temp.next!=null){

        temp.next=temp.next.next;
        System.out.println(s+"deleted from "+this.name);
        }
        else{
            System.out.println(s+ "not found in "+this.name);
        }
    }
    public int totalSong(){
        int c=0;
        Song temp=start;
        while(temp!=null){
            temp=temp.next;
            c++;

        }
        return c;
    }
 public void merge(Playlist p2){
    if(p2.start == null) return;

    if(this.start == null){
        this. start = p2.start;

    }else{
    Song temp1=this.start;
    Song temp2=p2.start;
    while(temp1.next!=null){
        temp1=temp1.next;

    }
    temp1.next=temp2;}
    System.out.println("Merge completed");
 }




    
}
