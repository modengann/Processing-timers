import processing.core.*;

public class App extends PApplet {
    int circle1X = 800;
    int circle1Y = 400;
    int circle1Size = 100;
    

    int startTime = -1000000;
    int delay = 3000;
  
    

   

    public static void main(String[] args) {
        PApplet.main("App");
    }

    public void setup() {
       
    }

    public void draw() {
        background(100);
        
        if(startTime + delay > millis()){
            circle(800,400,100);
        }
        

      

        
    }
    
    public void keyPressed(){
        startTime = millis();
    }
    

   

    public void settings() {
        size(1600, 1200);
    }
}
