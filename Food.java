import greenfoot.*;
import java.util.Random;

public class Food extends Actor {
    private Random r = new Random();
    private boolean isCorrectAnswer;
    private int answer;
    
    public Food(int answerValue, boolean isCorrect) {
        isCorrectAnswer = isCorrect;
        answer = answerValue;
        updateImage();
    }
    
    public void act() {
        // Reposition if overlapping with snake body
        while (getOneIntersectingObject(Body.class) != null) {
            setLocation(r.nextInt(MyWorld.getMyWidth()), r.nextInt(MyWorld.getMyHeight()));
        }
    }
    
    private void updateImage() {
        // Create a simple apple image with the answer
        GreenfootImage image = new GreenfootImage(20, 20);
        image.setColor(Color.RED); // All apples are red now
        image.fillOval(0, 0, 19, 19);
        image.setColor(Color.BLACK);
        image.drawString(String.valueOf(answer), 5, 15);
        setImage(image);
    }
    
    public boolean isCorrect() {
        return isCorrectAnswer;
    }
    
    public int getAnswer() {
        return answer;
    }
}