class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<numCourses;i++){ // create adj list
            adj.add(new ArrayList<>());
        }
        for(int i = 0;i<prerequisites.length;i++){ // fill/complete adj list
            int course = prerequisites[i][0];
            int pre = prerequisites[i][1];

            adj.get(pre).add(course);
        }
        int [] indeg = new int[numCourses];
        for(int i = 0;i< numCourses;i++){
            for(int nei : adj.get(i)){
                indeg[nei]++; // calculate indegree
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<numCourses;i++){ // add course in queue with indegree = 0
            if(indeg[i] == 0){
                q.add(i);
            }
        }
        int count = 0;
        while(!q.isEmpty()){ // BFS
            int node = q.poll();

            count++;

            for(int nei : adj.get(node)){
                indeg[nei]--; // decrease indegree by 1
                if(indeg[nei] == 0){
                    q.add(nei);
                }
            }
        }
        return count == numCourses;
    }
}