class Replace_all_digits_with_char{
    public static String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for(int i = 1; i<s.length(); i=i+2){
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }

        return new String(arr);
    }

    public static void main(String[] args){
        String s1 = "a1c1e1";
        String s2 = "a1b2c3d4e";

        System.out.println(replaceDigits(s1));
        System.out.println(replaceDigits(s2));
    }
}