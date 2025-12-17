import java.util.*;

public class Database {
    private static final List<int[]> attempts = new ArrayList<>();
    private static final Map<String,Integer> weakTopicsCount = new LinkedHashMap<>();

    public static void recordAttempt(int score, int total) {
        attempts.add(new int[]{score,total});
    }

    public static Object[][] getAttemptsTable() {
        Object[][] out = new Object[attempts.size()][4];
        for (int i=0;i<attempts.size();i++){
            int[] a = attempts.get(i);
            out[i][0] = i+1;
            out[i][1] = a[0];
            out[i][2] = a[1];
            out[i][3] = String.format("%d%%", (int)Math.round((a[0]*100.0)/a[1]));
        }
        return out;
    }

    public static int getOverallPercent(){
        if (attempts.isEmpty()) return 0;
        int sumScore=0, sumTotal=0;
        for (int[] a: attempts){ sumScore += a[0]; sumTotal += a[1]; }
        return (int)Math.round((sumScore*100.0)/sumTotal);
    }

    public static void recordWeakTopic(String topic) {
        if(topic==null) return;
        weakTopicsCount.put(topic, weakTopicsCount.getOrDefault(topic,0)+1);
    }

    public static java.util.List<String> getWeakTopics() {
        java.util.List<String> out = new ArrayList<>(weakTopicsCount.keySet());
        return out;
    }
}
