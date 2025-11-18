package CoreJava;

import java.util.Arrays;

public class StringMethods {
    public static void main(String[] args) {

        String s = " Hello Java World ";
        String s2 = "Hello Java World";

        // Length
        System.out.println("length(): " + s.length());

        // charAt()
        System.out.println("charAt(1): " + s.charAt(1));

        // equals()
        System.out.println("equals(): " + s.equals(s2));

        // equalsIgnoreCase()
        System.out.println("equalsIgnoreCase(): " + s.equalsIgnoreCase(" hello java world "));

        // compareTo()
        System.out.println("compareTo(): " + s.compareTo(s2));

        // contains()
        System.out.println("contains(\"Java\"): " + s.contains("Java"));

        // startsWith()
        System.out.println("startsWith(\" Hello\"): " + s.startsWith(" Hello"));

        // endsWith()
        System.out.println("endsWith(\"World \"): " + s.endsWith("World "));

        // indexOf()
        System.out.println("indexOf('J'): " + s.indexOf("J"));

        // lastIndexOf()
        System.out.println("lastIndexOf('l'): " + s.lastIndexOf("l"));

        // substring()
        System.out.println("substring(7): " + s.substring(7));
        System.out.println("substring(7, 11): " + s.substring(7, 11));

        // toUpperCase()
        System.out.println("toUpperCase(): " + s.toUpperCase());

        // toLowerCase()
        System.out.println("toLowerCase(): " + s.toLowerCase());

        // trim()
        System.out.println("trim(): " + s.trim());

        // repeat()
        System.out.println("repeat(2): " + s2.repeat(2));

        // split()
        System.out.println("split(): " + Arrays.toString(s2.split(" ")));

        // replace()
        System.out.println("replace(): " + s2.replace("Java", "Python"));

        // replaceAll() → Regex based
        System.out.println("replaceAll(): " + s2.replaceAll("a", "@"));

        // isEmpty()
        System.out.println("isEmpty(): " + "".isEmpty());

        // isBlank()
        System.out.println("isBlank(): " + "   ".isBlank());

        // join()
        System.out.println("join(): " + String.join("-", "Hello", "Java", "World"));

        // strip(), stripLeading(), stripTrailing() (Java 11+)
        System.out.println("strip(): " + s.strip());
        System.out.println("stripLeading(): " + s.stripLeading());
        System.out.println("stripTrailing(): " + s.stripTrailing());

        // toCharArray()
        System.out.println("toCharArray(): " + Arrays.toString(s2.toCharArray()));

        // Value Of
        int num = 123;
        System.out.println("valueOf(): " + String.valueOf(num));

        // format()
        System.out.println("format(): " + String.format("My number: %d", num));

        // contentEquals()
        StringBuilder sb = new StringBuilder("Hello Java World");
        System.out.println("contentEquals(): " + s2.contentEquals(sb));

        // matches()
        System.out.println("matches(): " + s2.matches(".*Java.*"));

        // compareToIgnoreCase()
        System.out.println("compareToIgnoreCase(): " + s.compareToIgnoreCase(s2));

        // concat()
        System.out.println("concat(): " + s2.concat("!!!"));
        System.out.println("isEmpty: "+s.isEmpty());
    }
}

