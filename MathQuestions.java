import greenfoot.*;
import java.util.Random;

public class MathQuestions extends Actor {
    private String question;
    private int answer;
    private Random random;

    public MathQuestions() {
        random = new Random();
        generateNewQuestion();
        updateImage();
    }

    public void generateNewQuestion() {
        String[] operations = {"+", "-", "×", "÷"};
        String operation = operations[random.nextInt(operations.length)];

        int num1, num2;

        if (operation.equals("+") || operation.equals("-")) {
            num1 = random.nextInt(50) + 1;
            num2 = random.nextInt(50) + 1;

            if (operation.equals("-")) {
                if (num2 > num1) {
                    int temp = num1;
                    num1 = num2;
                    num2 = temp;
                }
                answer = num1 - num2;
            } else {
                answer = num1 + num2;
            }
        } else {
            num1 = random.nextInt(9) + 1;
            num2 = random.nextInt(9) + 1;

            if (operation.equals("÷")) {
                answer = num1;
                num1 = num1 * num2;
            } else {
                answer = num1 * num2;
            }
        }

        question = num1 + " " + operation + " " + num2 + " = ?";
        updateImage();
    }

    private void updateImage() {
        GreenfootImage image = new GreenfootImage(question, 24, Color.BLACK, new Color(0, 0, 0, 0));
        setImage(image);
    }

    public String getQuestion() {
        return question;
    }

    public int getAnswer() {
        return answer;
    }

    public void act() {
        // No action needed
    }

    public void newQuestion() {
        generateNewQuestion();
    }
}