package stringExample;

public class StringMethods {
    public static void main(String[] args) {
        String name = "Nagaraj";

        // Using + operator
        String fullName1 = name + " Gurusamy";
        System.out.println(fullName1);

        // Using concat()
        String fullName2 = name.concat(" Gurusamy");
        System.out.println(fullName2);

        // Length
        String str1 = "Hello Java";
        System.out.println("Length: " + str1.length());

        // Upper & Lower Case
        String str2 = "Java Programming";
        System.out.println(str2.toUpperCase());
        System.out.println(str2.toLowerCase());

        // Substring
        String str3 = "Nagaraj Gurusamy";
        System.out.println(str3.substring(0, 7));
        System.out.println(str3.substring(8));

        // StartsWith & EndsWith
        String str4 = "Nagaraj";
        System.out.println(str4.startsWith("Na"));
        System.out.println(str4.endsWith("raj"));
    }
}
