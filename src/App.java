    import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        
        String key;
        int lang;
        System.out.println("Select language: 0 for Kinyarwanda, 1 for English, 2 for French");
        Scanner sc = new Scanner(System.in);
        lang = sc.nextInt();
        System.out.println("Enter key to get message: ");
        key = sc.next();
        System.out.println("Hello, World!");
        // Messages messages = new Messages();
        System.out.println(Messages.get(key, lang-1));

    }

}





