import greenfoot.*;
import java.util.Random;

public class MyWorld extends World {
    private static final int width = 40;
    private static final int height = 25;
    private Random r = new Random();
    private MathQuestions mathQuestion;
    
    public MyWorld() {
        super(40, 25, 20, false);
        Greenfoot.setSpeed(38);
        prepare();
        setPaintOrder(Counter.class, Head.class, Body.class, Food.class);
    }
    
    public static int getMyWidth() {
        return width;
    }
    
    public static int getMyHeight() {
        return height;
    }
    
    private void prepare() {
        Head head = new Head();
        addObject(head, getMyWidth()/2, getMyHeight()/2);
        
        // Add math question at the top of the screen
        mathQuestion = new MathQuestions();
        addObject(mathQuestion, getMyWidth()/2, 2);
        
        // Add initial food with answers
        addFoodWithAnswers();
    }
    
    public void addFoodWithAnswers() {
        // Remove any existing food
        removeObjects(getObjects(Food.class));
        
        // Get the correct answer from the math question
        int correctAnswer = mathQuestion.getAnswer();
        
        // Create correct answer food
        Food correctFood = new Food(correctAnswer, true);
        addObject(correctFood, r.nextInt(getMyWidth()), r.nextInt(getMyHeight()));
        
        // Create two decoy foods with wrong answers
        for (int i = 0; i < 2; i++) {
            int wrongAnswer;
            do {
                wrongAnswer = correctAnswer + r.nextInt(11) - 5; // Random number ±5 from correct answer
            } while (wrongAnswer == correctAnswer || wrongAnswer <= 0);
            
            Food decoyFood = new Food(wrongAnswer, false);
            addObject(decoyFood, r.nextInt(getMyWidth()), r.nextInt(getMyHeight()));
        }
    }
    
    public void generateNewQuestion() {
        mathQuestion.newQuestion();
        addFoodWithAnswers();
    }
}