package game;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import edu.monash.fit2099.engine.displays.Display;

public class Application {

    public static void main(String[] args) {Client client = new Client();
        GenerateContentResponse r1 = client.models.generateContent(
                "gemini-2.5-flash",
                "You are representing a npc Meat trader, that wants to barter for meat using Cooked meat/Steaks " +
                        "from the player. Give me a sentence about 10-15 words long, trying to get the interest of " +
                        "adventurers in the area. For example 'Hi adventurer, could I interest you in this cooked " +
                        "steak for the raw one you have'",
                null
        );
        System.out.println(r1.text());
        Display terminalDisplay = new Display();
        Earth earth = new Earth(terminalDisplay);
        try{
            for (String line : FancyMessage.GAME_TITLE.split("\n")) {
                new Display().println(line);
                try {
                    Thread.sleep(200);
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
            }

            earth.constructWorld();
            earth.run();
        }
        catch (Exception e) {
            // General exception, to help debugging.
            e.printStackTrace();
        }
    }
}
