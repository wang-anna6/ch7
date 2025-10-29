import java.util.Arrays;

public class ch7 {
    public static void main (String[] args) {
        for (boolean n: sieve(20)) {
        System.out.println(n);
        }
        for (int i : letterHist("Anna")) {
            System.out.println(i);
        }
        System.out.println(anagrams("spot", "pots"));
        System.out.println(anagrams("spo", "pots"));
        System.out.println(anagrams("christopher mayfield", "hi prof the camel is dry"));
    

    }
    
    public static int indexOfMax(int[] a) {
        int max = a[0];
        int i = 0;
        for (int n = 0; n < a.length; n++) {
            if (a[n] > max) {
                max = a[n];
                i = n;
            }
        }
        return i;
    }
    
    public static boolean[] sieve(int n) {
        boolean[] res = new boolean[n];
        for (int i = 2; i < res.length; i++) {
            res[i] = true;
        }

        for (int i = 2; i < res.length; i++) {
            if (res[i]) {
                for (int p = i*2; p < res.length; p++) {
                    if (p%i == 0) res[p] = false;
                }
            }
        }
        
        return res;
        
    }
    
    public static boolean areFactors(int n, int[] a) {
        for (int i : a) {
            if (n%i != 0) return false;
        }
        return true;
    }
    
    public static boolean arePrimeFactors(int n, int[] b) {
        for (int x : b) {
            for (int j = 2; j < n; j++) {
                if (x%j == 0 ) return false;
            }
        }
        int product = 1;
        for (int x : b) {
            product *= x;
        }
        
        return product == n;
    }
    
    public static int[] letterHist(String str) {
        int[] hist = new int[25];
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int index = ch - 'a';
            hist[index]++;
        }
        
        return hist;
    }
    
    public static boolean anagrams(String a, String b) {
        String a2 = "";
        String b2 = "";
        for (int i = 0; i < a.length(); i++) {
            if (a.substring(i, i+1).equals(" ")) continue;
            else {
                a2 += a.substring(i, i+1);
            }
        }
        
        for (int i = 0; i < b.length(); i++) {
            if (b.substring(i, i+1).equals(" ")) continue;
            else {
                b2 += b.substring(i, i+1);
            }
        }
        
        int[] ahist = letterHist(a2);
        int[] bhist = letterHist(b2);
        
        for (int i = 0; i < ahist.length; i++){
            if (ahist[i] != bhist[i]) return false;
        }
        return true;
    }
    
}