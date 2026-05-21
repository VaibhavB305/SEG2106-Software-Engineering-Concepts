package SEG2106.core;

public class TrafficLight implements EventHandler {

   private TrafficLightManager trafficLightManager;
   private String currentState;

   public TrafficLight(TrafficLightManager manager) {
       this.trafficLightManager = manager;
       this.trafficLightManager.addEventHandler(this);
       currentState = "northAndSouthLeftArrow"; // Initial state
       handleState();
   }

   private void handleState() {
       System.out.println("Current State: " + currentState);
       switch (currentState) {
           case "northAndSouthLeftArrow":
               trafficLightManager.northArrow();
               trafficLightManager.southArrow();
               scheduleGreenTimer("northAndSouthGreen");
               break;
           case "northAndSouthGreen":
               trafficLightManager.northGreen();
               trafficLightManager.southGreen();
               scheduleYellowTimer();
               break;
           case "northAndSouthYellow":
               trafficLightManager.northYellow();
               trafficLightManager.southYellow();
               scheduleRedTimer("northAndSouthRed");
               break;
           case "northAndSouthRed":
               trafficLightManager.northRed();
               trafficLightManager.southRed();
               scheduleGreenTimer("westAndEastLeftArrow"); // Transition to left-turn phase first
               break;
           case "westAndEastLeftArrow":
               trafficLightManager.westArrow();
               trafficLightManager.eastArrow();
               scheduleGreenTimer("westAndEastGreen"); // After left turn, go to full green
               break;
           case "westAndEastGreen":
               trafficLightManager.westGreen();
               trafficLightManager.eastGreen();
               scheduleYellowTimer();
               break;
           case "westAndEastYellow":
               trafficLightManager.westYellow();
               trafficLightManager.eastYellow();
               scheduleRedTimer("westAndEastRed");
               break;
           case "westAndEastRed":
               trafficLightManager.westRed();
               trafficLightManager.eastRed();
               scheduleGreenTimer("northAndSouthLeftArrow");  // Loop back
               break;
       }
   }

   private void scheduleYellowTimer() {
       new java.util.Timer().schedule(new java.util.TimerTask() {
           @Override
           public void run() {
               if (currentState.equals("northAndSouthGreen")) {
                   timerYellow();
               } else if (currentState.equals("westAndEastGreen")) {
                   timerYellow();
               }
           }
       }, 3000);  // Green light duration
   }

   private void scheduleRedTimer(String nextState) {
       new java.util.Timer().schedule(new java.util.TimerTask() {
           @Override
           public void run() {
               transitionTo(nextState);
           }
       }, 1000);  // Red light duration
   }

   private void scheduleGreenTimer(String nextState) {
       new java.util.Timer().schedule(new java.util.TimerTask() {
           @Override
           public void run() {
               transitionTo(nextState);
           }
       }, 1000);  // Green light after red phase
   }

   private void transitionTo(String newState) {
       System.out.println("Transitioning to: " + newState);
       currentState = newState;
       handleState();
   }

   @Override
   public boolean timerGreen() {
       System.out.println("timerGreen triggered in state: " + currentState);
       switch (currentState) {
           case "northAndSouthLeftArrow":
               transitionTo("northAndSouthGreen");
               break;
           case "northAndSouthYellow":
               transitionTo("westAndEastLeftArrow"); // Transition to left turn before full green
               break;
           case "westAndEastYellow":
               transitionTo("northAndSouthLeftArrow");
               break;
           default:
               System.out.println("No transition defined for timerGreen in state: " + currentState);
       }
       return true;
   }

   @Override
   public boolean timerYellow() {
       System.out.println("timerYellow triggered in state: " + currentState);
       switch (currentState) {
           case "northAndSouthGreen":
               transitionTo("northAndSouthYellow");
               break;
           case "westAndEastGreen":
               transitionTo("westAndEastYellow");
               break;
           default:
               System.out.println("No transition defined for timerYellow in state: " + currentState);
       }
       return true;
   }

   @Override
   public boolean lowTraffic() {
       transitionTo("northAndSouthLeftArrow");
       return true;
   }

   @Override
   public boolean moderateTraffic() {
       transitionTo("northAndSouthGreen");
       return true;
   }

   @Override
   public boolean highTraffic() {
       transitionTo("westAndEastGreen");
       return true;
   }
}
