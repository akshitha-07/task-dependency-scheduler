import java.util.*;

public class Main {

    // Graph: dependency -> list of tasks that depend on it
    private static final Map<String, List<String>> graph = new HashMap<>();
    private static final Set<String> tasks = new HashSet<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            String line = sc.nextLine().trim();
            if (line.equals("exit")) break;

            String[] parts = line.split("\\s+");

            if (parts[0].equals("add-task")) {
                addTask(parts[1]);
            } 
            else if (parts[0].equals("add-dependency")) {
                addDependency(parts[1], parts[2]);
            } 
            else if (parts[0].equals("schedule")) {
                schedule();
            } 
            else {
                System.out.println("Unknown command");
            }
        }
        sc.close();
    }

    private static void addTask(String task) {
        tasks.add(task);
        graph.putIfAbsent(task, new ArrayList<>());
        System.out.println("Task added: " + task);
    }

    // A depends on B → edge B -> A
    private static void addDependency(String task, String dependsOn) {
        if (!tasks.contains(task) || !tasks.contains(dependsOn)) {
            System.out.println("Error: Task not found");
            return;
        }
        graph.get(dependsOn).add(task);
        System.out.println("Dependency added: " + task + " depends on " + dependsOn);
    }

    private static void schedule() {
        Map<String, Integer> indegree = new HashMap<>();

        // initialize indegrees
        for (String t : tasks) {
            indegree.put(t, 0);
        }

        for (String u : graph.keySet()) {
            for (String v : graph.get(u)) {
                indegree.put(v, indegree.get(v) + 1);
            }
        }

        Queue<String> q = new ArrayDeque<>();
        for (String t : indegree.keySet()) {
            if (indegree.get(t) == 0) {
                q.add(t);
            }
        }

        List<String> order = new ArrayList<>();

        while (!q.isEmpty()) {
            String cur = q.poll();
            order.add(cur);

            for (String nei : graph.getOrDefault(cur, List.of())) {
                indegree.put(nei, indegree.get(nei) - 1);
                if (indegree.get(nei) == 0) {
                    q.add(nei);
                }
            }
        }

        if (order.size() != tasks.size()) {
            System.out.println("Error: Cycle detected. No valid execution order.");
            return;
        }

        System.out.println("Execution order:");
        for (String t : order) {
            System.out.println(t);
        }
    }
}
