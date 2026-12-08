
import java.util.ArrayList;
import java.util.Scanner;

// Represents one quiz question
class Question {
    String questionText;
    String[] options;
    int correctAnswer;

    Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class QuizApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Question> questions = new ArrayList<>();

        // Adding questions to the quiz
        questions.add(new Question(
            "Which language is used for Android development?",
            new String[]{"Python", "Java", "C", "HTML"}, 2));

        questions.add(new Question(
            "Which keyword is used to create a class in Java?",
            new String[]{"class", "method", "new", "public"}, 1));

        questions.add(new Question(
            "Which company developed Java?",
            new String[]{"Microsoft", "Google", "Sun Microsystems", "Apple"}, 3));

        questions.add(new Question(
            "Which symbol ends a Java statement?",
            new String[]{".", ":", ";", ","}, 3));

        questions.add(new Question(
            "Which collection allows duplicate elements?",
            new String[]{"ArrayList", "HashSet", "TreeSet", "None"}, 1));

        boolean playAgain = true;

        while (playAgain) {
            int score = 0;

            System.out.println("\n===== JAVA QUIZ APPLICATION =====");

            // Display each question and its options
            for (int i = 0; i < questions.size(); i++) {
                Question q = questions.get(i);

                System.out.println("\nQ" + (i + 1) + ". " + q.questionText);

                for (int j = 0; j < q.options.length; j++) {
                    System.out.println((j + 1) + ". " + q.options[j]);
                }

                int answer;

                // Validate the user's answer
                while (true) {
                    System.out.print("Enter your answer (1-4): ");

                    if (sc.hasNextInt()) {
                        answer = sc.nextInt();

                        if (answer >= 1 && answer <= 4) {
                            break;
                        }
                    } else {
                        sc.next();
                    }

                    System.out.println("Invalid input! Please enter 1 to 4.");
                }

                // Check the answer
                if (answer == q.correctAnswer) {
                    System.out.println("Correct answer!");
                    score++;
                } else {
                    System.out.println("Wrong answer!");
                    System.out.println("Correct answer: "
                        + q.options[q.correctAnswer - 1]);
                }
            }

            // Display final result
            System.out.println("\n===== QUIZ RESULT =====");
            System.out.println("Your score: " + score + "/" + questions.size());

            if (score == questions.size()) {
                System.out.println("Excellent! All answers are correct.");
            } else if (score >= 3) {
                System.out.println("Good job!");
            } else {
                System.out.println("Keep practising!");
            }

            // Ask whether the user wants to play again
            System.out.print("\nDo you want to play again? (yes/no): ");
            String choice = sc.next();

            playAgain = choice.equalsIgnoreCase("yes");
        }

        System.out.println("Thank you for playing!");
        sc.close();
    }
}
