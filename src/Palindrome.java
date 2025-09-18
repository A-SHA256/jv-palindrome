public class Palindrome {
    public boolean checker(String word) {
;       String[] arr = word.split("");
        boolean flag = true;
        int len = arr.length;
        for (int i = 0; i < len; i++) {
            if (!arr[i].equals(arr[len-1-i])) {
                flag = false;
                break;
            }
        }
        return flag;
    }
}
