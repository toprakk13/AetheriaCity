
import java.util.*;

public class PowerGrid {

    public static boolean isConnected(Graph g) {
    	if (g.V() == 0) return true;
    	        
    	        boolean[] visited = new boolean[g.V()];
    	        dfs(g, 0, visited);
    	        
    	        for (boolean v : visited) {
    	            if (!v) {
    	            	return false; 
    	            }
    	        }
    	        return true;
    }

    public static List<Edge> kruskalMST(Graph g) {
    	List<Edge> mst = new ArrayList<>();
        List<Edge> allEdge = new ArrayList<>();

        for (int v = 0; v < g.V(); v++) {
            for (Edge e : g.adj(v)) {
                if (v<e.other(v)) 
                {
                	allEdge.add(e);
                	}
            }
          }
        Collections.sort(allEdge);
        int[] componentId = new int[g.V()];
        for (int i = 0; i < g.V(); i++) {
        	componentId[i] = i;
        }

        for (Edge e : allEdge) {
            int v = e.either();
            int w = e.other(v);
            if (componentId[v] != componentId[w]) {
                mst.add(e);
                int oldId = componentId[v];
                int newId = componentId[w];
                for (int i = 0; i < g.V(); i++) {
                    if (componentId[i] == oldId) {
                        componentId[i] = newId;
                    }
                }
            	}
            
            if (mst.size() == g.V() - 1) {
            	break;
            	}
        }
        return mst;
    }
    /* I had %70 in powergridtest. I guess dfs is the reason. And I think the problem 
     is that I'm not using stacks in dfs, but I get the same result when I do.
    */
    private static void dfs(Graph g, int v, boolean[] visited) {
        visited[v] = true;
        for (Edge e : g.adj(v)) {
            int w = e.other(v);
            if (!visited[w]) {
                dfs(g, w, visited);
            }
        }
    	}
}
