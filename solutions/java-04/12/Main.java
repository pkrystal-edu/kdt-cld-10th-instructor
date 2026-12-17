import java.util.*;
public class Main {
    public static void main(String[] args) {
        String[] ids = {"a","b","c"};
        String[] reports = {"a c","a c","b c"};
        System.out.println(Arrays.toString(solution(ids, reports, 2)));
    }
    static int[] solution(String[] ids, String[] reports, int k) {
        Map<String, Set<String>> byTarget = new HashMap<>();
        for (String row : reports) {
            String[] pair = row.split(" ");
            byTarget.computeIfAbsent(pair[1], key -> new HashSet<>()).add(pair[0]);
        }
        Map<String,Integer> mail = new HashMap<>();
        for (Set<String> senders : byTarget.values()) {
            if (senders.size() < k) continue;
            for (String id : senders) mail.put(id, mail.getOrDefault(id,0)+1);
        }
        int[] result = new int[ids.length];
        for (int i=0; i<ids.length; i++) result[i] = mail.getOrDefault(ids[i],0);
        return result;
    }
}
