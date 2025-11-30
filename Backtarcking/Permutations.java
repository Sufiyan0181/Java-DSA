public class Permutations {

    static void permutations(String str, String ans){
        if(str.isEmpty()){
            System.out.println(ans);
        }

        for (int i = 0; i < str.length(); i++) {
            char currChar = str.charAt(i);
            String newString = str.substring(0, i) + str.substring(i+1);
            permutations(newString, ans + currChar);
        }
    }

    public static void main(String[] args) {
        String str = "a";
        permutations(str, "");
    }
}
