public class Song {
    String songname;
    String singer;
    int duration;
    Song next;

    public Song(String songname,String singer,int duration){
        this.songname=songname;
        this.singer=singer;
        this.duration=duration;

    }
    public void songInfo(){
        System.out.println("Title: "+this.songname+",  Artist: "+this.singer +"\n Length: "+ this.duration);
    }
}
