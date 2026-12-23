class Node {
    int val;
    int indegree;
    List<Node> next;

    Node(int val) {
        this.val = val;
        this.indegree = 0;
        this.next = new ArrayList<>();
    }
}

class Solution {
    public int[] findOrder(int numCourses, int[][] pre) {
        Node[] courses = new Node[numCourses];
        Deque<Node> q = new ArrayDeque<>();
        int completed=0;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            courses[i] = new Node(i);
        }

        for (var c : pre) {
            courses[c[1]].next.add(courses[c[0]]);
            courses[c[0]].indegree++;
        }

        for(Node n : courses){
            if(n.indegree == 0) q.offerLast(n);
        }
        while(!q.isEmpty()){
            Node temp=q.pollFirst();
            completed++;
            ans.add(temp.val);
            for(Node ne : temp.next){
                ne.indegree--;
                if(ne.indegree==0) q.offerLast(ne);
            }
        }
        return completed==numCourses?ans.stream().mapToInt(Integer::intValue).toArray():new int[0];
    }
}
