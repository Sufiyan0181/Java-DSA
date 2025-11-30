//public class LexicographicallySmallestString {
//    public static void main(String[] args) {
//        int N = 5;
//        int K = 73;
//        StringBuilder str = new StringBuilder();
//
//        for (int i = 0; i < N; i++) {
//            str.append('a');
//            K--;
//        }
//
//        int n = 26;
//        for (int i = N-1; i>=0 && K>0; i--){
//            while(K<n){
//                n--;
//            }
//            str.replace((char)(96+n));
//            K -= n;
//        }
//
//        System.out.println(str);
//
//
//    }
//}
