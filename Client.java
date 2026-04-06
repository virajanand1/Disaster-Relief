import java.util.*;

public class Client {
    private static final Random RAND = new Random();

    public static void main(String[] args) throws Exception {
        // List<Region> scenario = createRandomScenario(10, 10, 100, 1000, 100000);
        List<Region> scenario = createRandomScenario(5, 100, 1000, 100, 1000);
        System.out.println(scenario);
        
        Path allocation = findPath(scenario);
        if (allocation != null) {
            printResult(allocation);
        } else {
            System.out.println("No valid path found. :-(");
        }
    }

   /* Behavior: Finds the best path through a list of sites (Regions). The best path is the
      one that results in the most people being helped, or the path with the lowest cost in
      the case there are multiple paths that result in the most people being helped. If the list of
      sites is empty, null is returned.
      Exceptions: If the list of sites is null, an IllegalArgumentException is thrown.
      Parameters: sites, which is the list of Regions */
    public static Path findPath(List<Region> sites) 
    {
        if (sites == null) 
        {
            throw new IllegalArgumentException();
        }

        if (sites.isEmpty()) 
        {
            return null;
        }

        return findBestPath(new Path().extend(sites.get(0)), new HashSet<>(), sites, null);
    }

    /* Behavior: Helper method for findPath. Essentially creates paths by linking the end of the path
       to one of its neighbors, and then calls itself again with the neighbor set as the new end of the path
       to repeat the process till there are no more neighbors (which means all regions have been iterated
       over). There is also the set visitedRegions which keeps tracks of regions that have already been
       visited and thus cannot be the next destination in the path to prevent an endless cycle. It also
       updates the best path accordingly, by comparing the current path being worked on to the recorded
       best, being sure to update it to the current path given bestPast is null, the current path helps more
       people, or the current past helps the same # of people but is a lower cost. Finally, once all
       possible connections to the last region have been looked at, the last region is removed from the
       visited regions so it ensures the region can be visited again in a different path. 
       Returns: Returns the best path (bestPath, Path object)
       Parameters: currentPath (Path) - the path that is currently being explored
                   visitedRegions (Set<Regions>) - A set of regions our current path has currently visited
                   sites (List<Region>) - A list of all the regions
                   bestPath (Path) - the best path that we have recorded so far 
    */
    private static Path findBestPath(Path currentPath, Set<Region> visitedRegions,
                                     List<Region> sites, Path bestPath) 
    {
        Region lastRegion = currentPath.getEnd();
        visitedRegions.add(lastRegion);

        if (bestPath == null || 
            currentPath.totalPeople() > bestPath.totalPeople() || 
           (currentPath.totalPeople() == bestPath.totalPeople() && 
            currentPath.totalCost() < bestPath.totalCost())) 
        {
            bestPath = currentPath;
        }

        for (Region neighbor : sites) 
        {
            if (!visitedRegions.contains(neighbor) && lastRegion.canReach(neighbor)) 
            {
                bestPath = findBestPath(currentPath.extend(neighbor), visitedRegions, sites, bestPath);
            }
        }

        visitedRegions.remove(lastRegion);
        return bestPath;
    } 

    ///////////////////////////////////////////////////////////////////////////
    // PROVIDED HELPER METHODS - **DO NOT MODIFY ANYTHING BELOW THIS LINE!** //
    ///////////////////////////////////////////////////////////////////////////
    
    /**
    * Prints each path in the provided set. Useful for getting a quick overview
    * of all path currently in the system.
    * @param paths Set of paths to print
    */
    public static void printPaths(Set<Path> paths) {
        System.out.println("All Allocations:");
        for (Path a : paths) {
            System.out.println("  " + a);
        }
    }

    /**
    * Prints details about a specific path result, including the total people
    * helped and total cost.
    * @param path The path to print
    */
    public static void printResult(Path path) {
        System.out.println("Result: ");
        List<Region> regions = path.getRegions();
        System.out.print(regions.get(0).getName());
        for (int i = 1; i < regions.size(); i++) {
            System.out.print(" --($" + regions.get(i - 1).getCostTo(regions.get(i)) + ")-> " + regions.get(i).getName());
        }
        System.out.println();
        System.out.println("  People helped: " + path.totalPeople());
        System.out.printf("  Cost: $%.2f\n", path.totalCost());
    }

    /**
    * Creates a scenario with numRegions regions by randomly choosing the population 
    * and travel costs for each region.
    * @param numRegions Number of regions to create
    * @param minPop Minimum population per region
    * @param maxPop Maximum population per region
    * @param minCost Minimum cost of travel between regions
    * @param maxCost Maximum cost of travel between regions
    * @return A list of randomly generated regions
    */
    public static List<Region> createRandomScenario(int numRegions, int minPop, int maxPop,
                                                    double minCost, double maxCost) {
        List<Region> result = new ArrayList<>();

        // ranomly create regions
        for (int i = 0; i < numRegions; i++) {
            // int pop = RAND.nextInt(minPop, maxPop + 1);
            int pop = RAND.nextInt(maxPop - minPop + 1) + minPop;
            result.add(new Region("Region #" + i, pop));
        }

        // randomly create connections between regions
        for (int i = 0; i < numRegions; i++) {
            // int numConnections = RAND.nextInt(1, numLocs - i);
            Region site = result.get(i);
            for (int j = i + 1; j < numRegions; j++) {
                // flip a coin to decide whether or not to add each connection
                if (RAND.nextBoolean()) {
                    Region other = result.get(j);
                    // double cost = round2(RAND.nextDouble(minCostPer, maxCostPer));
                    double cost = round2(RAND.nextDouble() * (maxCost - minCost) + maxCost);
                    site.addConnection(other, cost);
                    other.addConnection(site, cost);
                }
            }
        }

        return result;
    }

    /**
    * Manually creates a simple list of regions to represent a known scenario.
    * @return A simple list of regions
    */
    public static List<Region> createSimpleScenario() {
        List<Region> result = new ArrayList<>();
        Region regionOne = new Region("Region #1", 100);
        Region regionTwo = new Region("Region #2", 50);
        Region regionThree = new Region("Region #3", 100);

        regionOne.addConnection(regionTwo, 200);
        regionOne.addConnection(regionThree, 300);

        regionTwo.addConnection(regionOne, 200);

        regionThree.addConnection(regionOne, 300);
        
        result.add(regionOne);   // Region #1: pop. 100 - [Region #2 (200.0), Region #3 (300.0)]
        result.add(regionTwo);   // Region #2: pop. 50 - [Region #1 (200.0)]
        result.add(regionThree); // Region #3: pop. 100 - [Region #1 (300.0)]

        return result;
    }   

    /**
    * Rounds a number to two decimal places.
    * @param num The number to round
    * @return The number rounded to two decimal places
    */
    private static double round2(double num) {
        return Math.round(num * 100) / 100.0;
    }
}
