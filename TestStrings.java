public class TestStrings {
    public static void main(String[] args) {
        String str1 = "example.doc";
        str1= str1.replace(".doc", ".pdf");
        System.out.println("The new string is " + str1);
        String one = "Hello";
        String two = "Goodbye";
        int compareResult = one.compareTo(two);
        System.out.println("The result of the comparison is " + one.equals(two));
        if (compareResult < 0) {
            System.out.println(one + " is less than " + two);
        } else if (compareResult > 0) {
            System.out.println(one + " is greater than " + two);
        } else {
            System.out.println(one + " is equal to " + two);
        }

        String a="ow";
        String b="the quick brown fox swallowed down the lazy chicken";

        //find number of occurrences of a substring in a string
        int count=0;
        int index=0;

        for(int i=0;i<b.length();i++){
            index=b.indexOf(a,index);
            if(index!=-1){
                count++;
                index++;
            }
        }
        System.out.println("The substring '" + a + "' occurs " + count + " times in the string.");
        boolean result = isPalindrome("racecar", "racecar");
        System.out.println("Is 'racecar' a palindrome? " + result);
    }

    public static boolean isPalindrome (String str1, String str2){
            StringBuilder sb = new StringBuilder(str1);
            String reversedStr1 = sb.reverse().toString();
            return reversedStr1.equals(str2);
    }
}
