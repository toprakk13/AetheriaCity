import java.util.*;

public class BootSequence {

    public static List<Integer> computeBootSequence(Digraph g, String[] labels) {
    	List<Integer> bootOrder = new ArrayList<>();
        boolean[] visited = new boolean[g.V()];
        boolean[] onStack = new boolean[g.V()];       
        Iterator<Integer>[] adjItr = (Iterator<Integer>[]) new Iterator[g.V()];
       
        for (int i = 0; i < g.V(); i++) {
            adjItr[i] = g.adj(i).iterator();
        
        }
        for (int i = 0; i < g.V(); i++) {
            if (!visited[i]) {
                Stack<Integer> dfsStack = new Stack<>();
                dfsStack.push(i);
                while (!dfsStack.isEmpty()) {
                    
                	int v = dfsStack.peek();

                    if (!visited[v]) {
                        visited[v] = true;
                        onStack[v] = true;
                    }
                    if (adjItr[v].hasNext()) {
                        int w = adjItr[v].next();                       
                        if (onStack[w]) {
                            throw new IllegalStateException("SYSTEM INFEASIBLE: Circular reference (deadlock) detected!");
                        }
                        
                        if (!visited[w]) {
                            dfsStack.push(w);
                        }
                    } 
                    else {                       
                        dfsStack.pop();
                        onStack[v] = false;                       
                        bootOrder.add(v); 
                    	}
                	}
            	 }
        		}

        return bootOrder;
    	}
}
