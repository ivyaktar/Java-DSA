public class Task4 {
    public static void main(String[] args) {
        String s1="AAABCDDEGFF";
        String s2="";
        
        for (int i=0;i<s1.length();i++){
            boolean common=false;
            
            for (int j=0;j<s2.length();j++){
            
                if (s1.charAt(i)==s2.charAt(j)){
               
                    common=true;
                    break;
                }}
            if (!common){
                s2+=s1.charAt(i);

                

            }}
        
    
            System.out.println(s2);
            
        

        
        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            int count = 0;

            for (int j = 0; j < s1.length(); j++) {
                if (s1.charAt(j) == ch) {
                    count++;
                }
            }

            System.out.println(ch + " - " + count);
        }

    }
    
}
