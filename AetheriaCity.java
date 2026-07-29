import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import java.io.File;
import java.util.*;
/**
 * AetheriaCity – Main entry point.
 *
 * Parse AetheriaCity.xml, build the required graphs, and call your
 * implementations in sequence.
 *
 * Usage:
 *   javac *.java -d .
 *   java AetheriaCity <AetheriaCity>
 */
public class AetheriaCity {

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("Usage: java AetheriaCity <xml-file>");
            return;
        }
        Document doc = parseXML(args[0]);

        // TODO: Parse <districts>, build Graph, call PowerGrid
        // TODO: Parse <bootDependencies>, build Digraph, call BootSequence
        // TODO: Parse <fiberLinks>, build Digraph, call CommHubs
        // TODO: Parse <leakScenarios>, call BioLeakContainment
        printBanner("AETHERIA CITY – Full System Boot Report");
        printBanner("PART A  |  Power Grid");
        NodeList distNodes = doc.getElementsByTagName("district");
        int numDist = distNodes.getLength();
        Graph powerGraph = new Graph(numDist);
        String[] distName = new String[numDist];

        for (int i = 0; i < numDist; i++) {
            Element dist = (Element) distNodes.item(i);
            int id = Integer.parseInt(getText(dist, "id").substring(1)); 
            distName[id] = getText(dist, "name");
            
            NodeList links = dist.getElementsByTagName("link");
            for (int j = 0; j < links.getLength(); j++) {
                Element link = (Element) links.item(j);
                int target = Integer.parseInt(getText(link, "target").substring(1));
                double cost = Double.parseDouble(getText(link, "cableCost"));
                powerGraph.addEdge(new Edge(id, target, cost));
            }
        	}
        
        boolean connected = PowerGrid.isConnected(powerGraph);
        System.out.println("City fully connected? " + (connected ? "YES ✓" : "NO"));
        
        List<Edge> mst = PowerGrid.kruskalMST(powerGraph);
        System.out.println("\nMinimum Spanning Tree (" + mst.size() + " cables):");
        int totalCost = 0;
        for (Edge e : mst) {
            int v = e.either();
            int w = e.other(v);
            System.out.printf("  %-22s ↔ %-22s cost: %d\n", distName[v], distName[w], (int)e.weight());
            totalCost += (int)e.weight();
        }
        System.out.println("Total minimum cable cost: " + totalCost + " units");

        
        printBanner("PART B  |  Master Boot Sequence (valid order)");
        NodeList bootNodes = doc.getElementsByTagName("s");
        int numBootNodes = bootNodes.getLength();
        Digraph bootGraph = new Digraph(numBootNodes);
        String[] bootNames = new String[numBootNodes];

        for (int i = 0; i < numBootNodes; i++) {
            Element s = (Element) bootNodes.item(i);
            int id = Integer.parseInt(getText(s, "id").substring(1)); 
            bootNames[id] = getText(s, "name");
            
            NodeList reqs = s.getElementsByTagName("req");
            for (int j = 0; j < reqs.getLength(); j++) {
                int reqId = Integer.parseInt(reqs.item(j).getTextContent().substring(1));
                bootGraph.addEdge(reqId, id);
            }
        }
        
        System.out.println("=== Part B: Master Boot Sequence ===");
        try {
            List<Integer> bootOrder = BootSequence.computeBootSequence(bootGraph, bootNames);
            System.out.println("Valid boot sequence found:");
            for (int i = 0; i < bootOrder.size(); i++) {
                int id = bootOrder.get(i);
                System.out.println("  Step  " + (i + 1) + ": " + bootNames[id] + " (id=" + id + ")");
            }
        } 
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        printBanner("PART C  |  Secure Communication Hubs (SCCs)");
        NodeList fiberNodes = doc.getElementsByTagName("station");
        int numFiberNodes = fiberNodes.getLength();
        Digraph fiberGraph = new Digraph(numFiberNodes);
        String[] fiberNames = new String[numFiberNodes];

        for (int i = 0; i < numFiberNodes; i++) {
            Element st = (Element) fiberNodes.item(i);
            int id = Integer.parseInt(getText(st, "id").substring(1)); 
            fiberNames[id] = getText(st, "name");
            
            NodeList outgoingLinks = st.getElementsByTagName("link");
            for (int j = 0; j < outgoingLinks.getLength(); j++) {
                Element link = (Element) outgoingLinks.item(j);
                int target = Integer.parseInt(getText(link, "target").substring(1));
                fiberGraph.addEdge(id, target);
            }
        }
        
        
        CommHubs.findHighInteractionZones(fiberGraph, fiberNames);

        printBanner("PART D  |  Bio-Leak Containment Protocol");
        NodeList leakNode = doc.getElementsByTagName("scenario");
        Element scenario = (Element) leakNode.item(0);
        int leak = Integer.parseInt(getText(scenario, "sourceId").substring(1));

        System.out.println("Leak origin: " + fiberNames[leak] + " (id=" + leak + ")\n");

       
        System.out.println("=== Part D, Task 1 " + fiberNames[leak] + "(" + leak + ") ===");
        List<Integer> reachable = BioLeakContainment.dfsReachable(fiberGraph, leak, fiberNames);
        System.out.println("Stations at risk (" + reachable.size() + "):");
        for (int id : reachable) {
            System.out.println("  " + fiberNames[id] + "(" + id + ")");
        }
        System.out.println();

        
        System.out.println("=== Part D, Task 2 " + fiberNames[leak] + "(" + leak + ") ===");
        System.out.println("Evacuation priority layers:");
        List<List<Integer>> layers = BioLeakContainment.bfsLayers(fiberGraph, leak, fiberNames);
        
        for (int i = 0; i < layers.size(); i++) {
            List<Integer> layer = layers.get(i);
            if (layer.isEmpty()) {
            	continue;
            }
            
            String label = (i == 0) ? "Layer 0 (source)     " : "Layer " + i + " (priority " + i + ")";
            StringBuilder sb = new StringBuilder();
            
            for (int j = 0; j < layer.size(); j++) {
                int v = layer.get(j);
                sb.append(fiberNames[v]).append("(").append(v).append(")");
                if (j < layer.size() - 1) {
                	sb.append(", ");
                	}
            }
            System.out.println("  " + label + ": " + sb.toString());
        }
    }

    // ── XML helpers ──────────────────────────────────────────────────

    private static Document parseXML(String filename) throws Exception {
        File file = new File(filename + ".xml");
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(file);
        doc.getDocumentElement().normalize();
        return doc;
    }

    private static String getText(Element parent, String tag) {
        NodeList nl = parent.getElementsByTagName(tag);
        if (nl.getLength() == 0) return "";
        return nl.item(0).getTextContent().trim();
    }

    static void printBanner(String title) {
        String line = "═".repeat(60);
        System.out.println("\n" + line);
        System.out.println("  " + title);
        System.out.println(line);
    }
}
