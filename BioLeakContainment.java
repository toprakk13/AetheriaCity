import java.util.*;

public class BioLeakContainment {

    public static List<Integer> dfsReachable(Digraph g, int source, String[] labels) {
    	List<Integer> reach = new ArrayList<>();
        boolean[] visited = new boolean[g.V()];
        Stack<Integer> stack = new Stack<>();
        stack.push(source);
       
        while (!stack.isEmpty()) {
            int v = stack.pop();
            if (!visited[v]) {
                visited[v] = true;
                reach.add(v);
               
                for (int w : g.adj(v)) {
                    if (!visited[w]) {
                        stack.push(w);
                    }
                }
            }
           }
    return reach;
      }

    public static List<List<Integer>> bfsLayers(Digraph g, int source, String[] labels) {
    	List<List<Integer>> layers = new ArrayList<>();
        int[] distTo = new int[g.V()];
        Arrays.fill(distTo, -1);
        Queue<Integer> queue = new LinkedList<>();
        queue.add(source);
        distTo[source] = 0;
       
        while (!queue.isEmpty()) {
            int v = queue.poll();
            int d = distTo[v];
              while (layers.size() <= d) {
                layers.add(new ArrayList<>());
            }
            layers.get(d).add(v);
            for (int w : g.adj(v)) {
                if (distTo[w] == -1) { 
                    distTo[w] = d + 1;
                    queue.add(w);
                }
            }
        }
   return layers;
   }
    
}
