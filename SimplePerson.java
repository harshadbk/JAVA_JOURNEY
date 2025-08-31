public class SimplePerson {
    public static void main(String[] args) {
        String str1 = new String("Hello");
        String str2 = new String("Hello");
        String str3 = str1; // Both str1 and str3 reference the same object

        System.out.println("str1.equals(str2): " + str1.equals(str2)); // true, content comparison
        System.out.println("str1.equals(str3): " + str1.equals(str3)); // true, content comparison

        // Using the default equals() for reference comparison
        System.out.println("str1.equals(null): " + str1.equals(null)); // false
        System.out.println("str1.equals(str2): " + str1.equals(str2)); // false, reference comparison
        System.out.println("str1.equals(str3): " + str1.equals(str3)); // true, reference comparison
    }
}
