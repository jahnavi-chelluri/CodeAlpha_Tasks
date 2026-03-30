import java.util.Scanner;

public class AiChatbot {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        String word;

        System.out.println("AI Chatbot started. Type 'bye' to exit.");

        while (true) {

            System.out.print("You: ");
            word = sc.nextLine().toLowerCase();

            if (word.equals("hi") || word.equals("hello") || word.equals("hii")) {
                System.out.println("Bot: Hello! Nice to meet you.");
            }

            else if (word.equals("how are you")) {
                System.out.println("Bot: I am fine. Thanks for asking!");
            }

            else if (word.equals("name") || word.equals("what is your name")) {
                System.out.println("Bot: I am a simple Java AI Chatbot.");
            }

            else if (word.equals("who created you")) {
                System.out.println("Bot: I was created using Java programming.");
            }

            else if (word.equals("help")) {
                System.out.println("Bot: You can greet me, ask my name, or type bye to exit.");
            }

            else if (word.equals("bye")) {
                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }

            else {
                System.out.println("Bot: Sorry, I don't understand your question.");
            }
        }

        sc.close();
    }
}
