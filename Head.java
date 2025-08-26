import greenfoot.*;

public class Head extends Actor {
    private boolean ai;
    static private boolean alive;
    private int direction = 0;
    private int length = 3;
    private static final int scale = 3;
    private Body nextNode = null;
    private boolean temp1 = false;
    
    public void act() {
        if (alive) {
            if (ai) {
                
            } else {
                if (Greenfoot.isKeyDown("right") && direction != 2) direction = 0;
                else if (Greenfoot.isKeyDown("down") && direction != 3) direction = 1;
                else if (Greenfoot.isKeyDown("left") && direction != 0) direction = 2;
                else if (Greenfoot.isKeyDown("up") && direction != 1) direction = 3;
            }
            
            setRotation(direction * 90);
            nextNode = new Body(length - 1, direction * 90, nextNode);
            getWorld().addObject(nextNode, getX(), getY());
            move(1);
            
            Food food = (Food) getOneIntersectingObject(Food.class);
            if (food != null) {
                if (food.isCorrect()) {
                    foundFood();
                } else {
                    shrink();
                }
                
                ((MyWorld) getWorld()).generateNewQuestion();
            }
            
            if (getOneIntersectingObject(Body.class) != null || isAtEdge()) {
                death();
            }
        } else {
            if (Greenfoot.isKeyDown("up") || Greenfoot.isKeyDown("down") || 
                Greenfoot.isKeyDown("left") || Greenfoot.isKeyDown("right")) {
                temp1 = true;
            }
            
            if ((Greenfoot.isKeyDown("up") || Greenfoot.isKeyDown("down") || 
                 Greenfoot.isKeyDown("left") || Greenfoot.isKeyDown("right")) && temp1) {
                Greenfoot.setWorld(new MyWorld());
            }
        }
    }
    
    private void foundFood() {
        length += 1;
        if (nextNode != null) {
            nextNode.increase();
        }
    }
    
    private void shrink() {
    
        death();
    }
    
    public boolean isAIEdge() {
        if (getX() < 0 || getX() >= MyWorld.getMyWidth() || 
            getY() < 0 || getY() >= MyWorld.getMyHeight()) {
            return true;
        }
        return false;
    }
    
    public void death() {
        Counter counter = new Counter("Score: ");
        getWorld().addObject(counter, MyWorld.getMyWidth() / 2, MyWorld.getMyHeight() / 2);
        counter.setValue(length);
        alive = false;

}
    
    public static int getScale() {
        return scale;
    }
    
    public static boolean getAlive() {
        return alive;
    }
    
    public Head() {
        ai = false;
        alive = true;
    }
    
    public Head(boolean aiControlled) {
        ai = aiControlled;
        alive = true;
    }
}