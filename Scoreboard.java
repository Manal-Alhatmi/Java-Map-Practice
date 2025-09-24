import java.util.HashMap;
import java.util.Map;

class Scoreboard {

    public String findTopPlayer(Map<String, Integer> scores) {
        if (scores == null || scores.isEmpty()) {
            return null;
        }

        String topPlayer = null;
        int maxScore = -1;
        System.out.println("Iterate entries (name=score):");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(" - " + entry.getKey() + " = " + entry.getValue());
        }

        return topPlayer;
    }
}