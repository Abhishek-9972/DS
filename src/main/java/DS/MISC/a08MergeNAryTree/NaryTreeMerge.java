package DS.MISC.a08MergeNAryTree;

import java.util.*;

public class NaryTreeMerge {

    public Node mergeNary(Node a, Node b) {
        if (a == null) return b;
        if (b == null) return a;

        Node root = new Node(a.val + b.val);
        int n = Math.max(a.children.size(), b.children.size());
        for (int i = 0; i < n; i++) {
            Node ca = i < a.children.size() ? a.children.get(i) : null;
            Node cb = i < b.children.size() ? b.children.get(i) : null;
            root.children.add(mergeNary(ca, cb));
        }
        return root;
    }

}

class Node {
    int val;
    List<Node> children;

    Node(int val) {
        this.val = val;
        this.children = new ArrayList<>();
    }

    Node(int val, List<Node> children) {
        this.val = val;
        this.children = children;
    }
}