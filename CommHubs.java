import java.util.*;

public class CommHubs {

    public static void findHighInteractionZones(Digraph g, String[] labels) {
    	System.out.println("=== Part C: Secure Communication Hubs ===");
    	        Stack<Integer> finishStack = new Stack<>();
    	        boolean[] visited = new boolean[g.V()];
    	        boolean[] finished = new boolean[g.V()];
    	        for (int i = 0; i < g.V(); i++) {
    	            if (!visited[i]) {
    	                Stack<Integer> dfsStack = new Stack<>();
    	                dfsStack.push(i);
    	                while (!dfsStack.isEmpty()) {
    	                    int v = dfsStack.peek();
    	                    if (!visited[v]) {
    	                        visited[v] = true;
    	                        for (int w : g.adj(v)) {
    	                            if (!visited[w]) {
    	                            	dfsStack.push(w);
    	                            }
    	                        }
    	                    }
    	                     else {
    	                        int done = dfsStack.pop();
    	                        if (!finished[done]) {
    	                            finishStack.push(done);
    	                            finished[done] = true;
    	                        	}
    	                    	}
    	                	}
    	            }
    	        	}
    	        Digraph revG = g.reverse();
    	        Arrays.fill(visited, false);
    	        List<List<String>> SCCs = new ArrayList<>();
    	        int highICount = 0;
    	        while (!finishStack.isEmpty()) {
    	            int root = finishStack.pop();
    	            if (!visited[root]) {
    	                List<String> component = new ArrayList<>();
    	                Stack<Integer> dfsStack = new Stack<>();
    	                dfsStack.push(root);
    	                visited[root] = true;

    	                while (!dfsStack.isEmpty()) {
    	                    int v = dfsStack.pop();
    	                    component.add(labels[v]);
    	                    for (int w : revG.adj(v)) {
    	                        if (!visited[w]) {
    	                            visited[w] = true;
    	                            dfsStack.push(w);
    	                        	}
	    	                    	}
	    	                } 
    	                if (component.size() > 1) {
    	                	highICount++;
    	                }
    	                SCCs.add(component);
    	            	}
    	        	}

    	        System.out.println("Total SCCs found: " + SCCs.size());
    	        for (int i = 0; i < SCCs.size(); i++) {
    	            List<String> scc = SCCs.get(i);
    	            String zoneTag = scc.size() > 1 ? " [HIGH-INTERACTION ZONE]" : "";
    	            
    	            StringBuilder sb = new StringBuilder();
    	            sb.append("  SCC-").append(i).append(zoneTag).append(": {");
    	            for (int j = 0; j < scc.size(); j++) {
    	                sb.append(scc.get(j));
    	                if (j < scc.size() - 1) {
    	                	sb.append(", ");
    	                }
    	            	}
    	            sb.append("}");
    	            System.out.println(sb.toString());
    	        }
    	        System.out.println("High-Interaction Zones: " + highICount);
    	   }
}
