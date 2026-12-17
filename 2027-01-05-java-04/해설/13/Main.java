public class Main {
    public static void main(String[] args) {
        String[][] requests = {{"a","솔"}, {"b","솔"}, {"a","솔"},
                {"c","달"}, {"d","빛"}};
        int seats = 2;
        var names = new java.util.HashMap<String,String>();
        var confirmed = new java.util.ArrayList<String>();
        var waiting = new java.util.ArrayDeque<String>();
        for (String[] request : requests) {
            String id = request[0];
            if (names.putIfAbsent(id, request[1]) != null) continue;
            if (confirmed.size() < seats) confirmed.add(id);
            else waiting.addLast(id);
        }
        if (args.length > 0 && confirmed.remove(args[0]) && !waiting.isEmpty()) {
            confirmed.add(waiting.removeFirst());
        }
        System.out.println("확정 " + labels(confirmed, names));
        System.out.println("대기 " + labels(waiting, names));
    }
    static java.util.List<String> labels(Iterable<String> ids, java.util.Map<String,String> names) {
        var result = new java.util.ArrayList<String>();
        for (String id : ids) result.add(names.get(id) + "(" + id + ")");
        return result;
    }
}
