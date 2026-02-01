public class prevfinal2 {
    public static void main(String[] args) {
        String answer = charShifter("Scary", 3);
        System.out.println(answer);
        
    }
    public static String charShifter(String s,int n){
        String s2="";
        for (int i=0;i<s.length();i++){
            if (s.charAt(i)>='a' && s.charAt(i)<='z'){
                if ((s.charAt(i)-n)<97){
                s2+=(char)(26+(s.charAt(i)-n));//(char) (122- (96-((s.charAt(i)-n)))

                }
                else{
                    s2+=(char)((s.charAt(i)-n));
                }

            }
            else{
                s2+=s.charAt(i);
            }

        }
        return s2;

    }
}
