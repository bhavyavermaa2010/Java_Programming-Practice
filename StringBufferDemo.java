public class practise {
    public static void main(String[] args){
		String str1 = "MyString";
		String str2 = new String("MyString");
        String str3="MyString";
		System.out.println(str1 == str3); 
		System.out.println(str1.equals(str2)); 
	}
}



public class practise2 {
	public static void main(String[] args){
		String str1="HELLO";
		String str2=new String("WORLD");
		String result= str1+" "+str2;
		System.out.println(result);
		int length=result.length();
		System.out.println(length);
		char ch = result.charAt(1);
		System.out.println(ch);
		System.out.println(str1.replace('L', 'b'));
        String sentence ="Life Is Going Good!";
        String sub = sentence.substring(0,4);
        System.out.println(sub);
        System.out.println(sentence. toLowerCase());
        System.out.println(sentence. toUpperCase());
        String s="   Hii I m there";
        System.out.println(s.trim());

        String exp1="JAVA";
        System.out.println(exp1.compareTo("C"));
        System.out.println(exp1.compareTo("PYTHON"));
        System.out.println(exp1.compareTo("JAVA"));
	}
}


public class StringBuilderDemo {
    public static void main(String[] args) {
        // StringBuilder object create
        StringBuilder sb = new StringBuilder("Hello");

        // Append (add at end)
        sb.append(" World");
        System.out.println("After append: " + sb);

        // Insert at index
        sb.insert(5, " Java");
        System.out.println("After insert: " + sb);

        // Replace characters
        sb.replace(6, 10, "Python");
        System.out.println("After replace: " + sb);

        // Delete characters
        sb.delete(6, 12);
        System.out.println("After delete: " + sb);

        // Reverse string
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // Length and capacity
        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());
    }
}


public class StringBufferDemo {
    public static void main(String[] args) {
        // Create StringBuffer object
        StringBuffer sb = new StringBuffer("Hello");

        // Append text
        sb.append(" World");
        System.out.println("After append: " + sb);

        // Insert text
        sb.insert(5, " Java");
        System.out.println("After insert: " + sb);

        // Replace characters
        sb.replace(6, 10, "Python");
        System.out.println("After replace: " + sb);

        // Delete characters
        sb.delete(6, 12);
        System.out.println("After delete: " + sb);

        // Reverse string
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // Length and Capacity
        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());
    }
}
