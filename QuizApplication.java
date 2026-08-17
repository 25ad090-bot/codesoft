import java.util.Scanner;
import java.util.concurrent.*;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class QuizApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Question[] quiz = {
                new Question(
                        "1. Which language is used for Android App Development?",
                        new String[]{"1. Python", "2. Java", "3. C", "4. HTML"},
                        2),

                new Question(
                        "2. Who invented Java?",
                        new String[]{"1. James Gosling", "2. Dennis Ritchie", "3. Bjarne Stroustrup", "4. Guido van Rossum"},
                        1),

                new Question(
                        "3. Which keyword is used to create an object in Java?",
                        new String[]{"1. class", "2. object", "3. new", "4. create"},
                        3),

                new Question(
                        "4. Which company developed Java?",
                        new String[]{"1. Microsoft", "2. Apple", "3. Sun Microsystems", "4. Google"},
                        3),

                new Question(
                        "5. Which method is the entry point of a Java program?",
                        new String[]{"1. start()", "2. run()", "3. main()", "4. init()"},
                        3)
        };

        int score = 0;
        int[] userAnswers = new int[quiz.length];

        System.out.println("=================================");
        System.out.println("      ONLINE QUIZ APPLICATION");
        System.out.println("=================================");
        System.out.println("You have 10 seconds for each question.\n");

        for (int i = 0; i < quiz.length; i++) {

            System.out.println(quiz[i].question);

            for (String option : quiz[i].options) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (1-4): ");

            ExecutorService executor = Executors.newSingleThreadExecutor();

            Future<Integer> future = executor.submit(() -> {
                return sc.nextInt();
            });

            try {
                int answer = future.get(10, TimeUnit.SECONDS);
                userAnswers[i] = answer;

                if (answer == quiz[i].correctAnswer) {
                    System.out.println("Correct!\n");
                    score++;
                } else {
                    System.out.println("Wrong!\n");
                }

            } catch (TimeoutException e) {
                System.out.println("\nTime's Up! Moving to next question.\n");
                userAnswers[i] = 0;
            } catch (Exception e) {
                System.out.println("Invalid Input!\n");
                userAnswers[i] = 0;
            }

            executor.shutdownNow();
        }

        System.out.println("\n=================================");
        System.out.println("           RESULT");
        System.out.println("=================================");

        System.out.println("Total Questions : " + quiz.length);
        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers   : " + (quiz.length - score));
        System.out.println("Score           : " + score + "/" + quiz.length);

        double percentage = (score * 100.0) / quiz.length;
        System.out.printf("Percentage      : %.2f%%\n", percentage);

        System.out.println("\n========== SUMMARY ==========");

        for (int i = 0; i < quiz.length; i++) {
            System.out.println("\nQuestion " + (i + 1) + ":");

            if (userAnswers[i] == quiz[i].correctAnswer) {
                System.out.println("Status : Correct");
            } else {
                System.out.println("Status : Incorrect");
                System.out.println("Correct Answer : Option "
                        + quiz[i].correctAnswer + " ("
                        + quiz[i].options[quiz[i].correctAnswer - 1].substring(3)
                        + ")");
            }
        }

        System.out.println("\nThank you for playing!");

        sc.close();
    }
}