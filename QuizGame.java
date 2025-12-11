import java.util.*;

public class QuizGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // List to store 5 questions
        ArrayList<Question> questions = new ArrayList<>();

        // Add questions
        questions.add(new Question(
                "What is the capital of France?",
                "Berlin", "London", "Paris", "Rome",
                'C'));

        questions.add(new Question(
                "Which planet is known as the Red Planet?",
                "Earth", "Mars", "Jupiter", "Saturn",
                'B'));

        questions.add(new Question(
                "Which is the largest ocean?",
                "Indian", "Arctic", "Atlantic", "Pacific",
                'D'));

        questions.add(new Question(
                "Who invented Java Programming?",
                "James Gosling", "Dennis Ritchie", "Bjarne Stroustrup", "Guido Van Rossum",
                'A'));

        questions.add(new Question(
                "Which is the capital of India?",
                "Mumbai", "New Delhi", "Kolkata", "Chennai",
                'B'));

        while (true) {
            int score = 0;

            System.out.println("\n--- Welcome to Quiz Game ---");

            // Loop through all questions
            for (int i = 0; i < questions.size(); i++) {
                Question q = questions.get(i);

                System.out.println("\nQ" + (i + 1) + ": " + q.questionText);
                System.out.println("A) " + q.optionA);
                System.out.println("B) " + q.optionB);
                System.out.println("C) " + q.optionC);
                System.out.println("D) " + q.optionD);

                System.out.print("Enter your answer (A/B/C/D): ");
                char ans = sc.next().toUpperCase().charAt(0);

                if (ans == q.correctAnswer) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Wrong! Correct answer: " + q.correctAnswer);
                }
            }

            // Final score
            System.out.println("\n--- Final Score: " + score + "/" + questions.size() + " ---");

            // Ask to restart
            System.out.print("Do you want to play again? (Y/N): ");
            char again = sc.next().toUpperCase().charAt(0);

            if (again != 'Y') {
                System.out.println("Thanks for playing!");
                break;
            }
        }
    }
}
