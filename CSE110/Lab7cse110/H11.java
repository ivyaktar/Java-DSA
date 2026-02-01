public class H11 {
    public static void main(String[] args) {
        String s = "The quick brown fox jumps over the lazy dog";

        int count = isVowel(s);
        System.out.println("Number of vowels in the string: " + count);
        String s2 = "The quick brown fox jumps over the lazy dog";
        int count1 = isConsonant(s2);
        System.out.println("Number of consonants in the string: " + count1);
        String [] names = {"Bob", "Alice", "Max", "Marry", "Rosy"};
        System.out.println( "The total number of vowels in the array is:" + vowelSum(names));
        System.out.println( "The total number of consonants in the array is:" + consonantSum(names));

    }

    public static int isVowel(String s) {
        String vow = "aeiou";
        int c = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i)); // Convert to lowercase for consistency
            for (int j = 0; j < vow.length(); j++) {
                if (ch == vow.charAt(j)) {
                    c++;
                }
            }

        }
        return c;
    }

    public static int isConsonant(String s) {
        int c = 0;
        String vow = "aeiouAEIOU"; // Handle both uppercase and lowercase vowels

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int isVowelCount = 0;

            // Count matches with vowels
            for (int j = 0; j < vow.length(); j++) {
                if (ch == vow.charAt(j)) {
                    isVowelCount++;
                }
            }

            // If not a vowel and is a letter, count as a consonant
            if (isVowelCount == 0 && ((int) ch != 32 && ((65 <= (int) ch && (int) ch <= 90) || (97 <= (int) ch && (int) ch <= 122)))) {
                c++;
            }
        }
        return c;
    }
    public static int vowelSum (String [] s){
        int sum=0;
        for (int i=0;i<s.length;i++){
            String s1=s[i];
            int c=isVowel(s1);
            sum+=c;
             

        }
        return sum;


    }
    public static int consonantSum (String [] s){
        int sum=0;
        for (int i=0;i<s.length;i++){
            String s1=s[i];
            int c=isConsonant(s1);
            sum+=c;
             

        }
        return sum;
    }

}
