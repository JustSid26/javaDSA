package AdvancedTopics;

import java.util.Stack;

public class Trie {
    private static class Node{
        Node[] next = new Node[26];
        int pass = 0;
        int end = 0;
    }
    private final Node root = new Node();
    public void insert(String word){
        if(word == null) return;
        Node curr = root;
        curr.pass++;

        for(char c : word.toCharArray()){
            int index = c - 'a';
            if(curr.next[index] == null)
                curr.next[index] = new Node();
            curr = curr.next[index];
            curr.pass++;
        }
        curr.end++;
    }
    public boolean contains(String word){
        Node n = walk(word);
        return n!=null && n.end > 0;
    }
    public boolean startsWith(String prefix){
        return walk(prefix) != null;
    }

    public int countPrefix(String prefix){
        Node n = walk(prefix);
        return n == null ? 0 : n.pass;
    }

    private Node walk(String s){
        if(s == null) return null;
        Node curr = root;
        for(char c : s.toCharArray()){
            if(c < 'a' || c > 'z') return null;
            int index = c - 'a';
            if(curr.next[index] == null) return null;
            curr = curr.next[index];
        }
        return curr;
    }

    public boolean delete(String word){
        if(!contains(word)) return false;
        Stack<Node> st = new Stack<>();
        Stack<Integer> pathIndex = new Stack<>();
        Node curr = root;
        st.push(curr);
        for(char c : word.toCharArray()){
            int index = c - 'a';
            st.push(curr);
            pathIndex.push(index);
            curr = curr.next[index];
        }
        curr.end--;

        for(int i = word.length(); i>=0; i--){
            Node node = st.pop();
            node.pass--;
            if(i > 0){
                Node parent = st.peek();
                int index = pathIndex.pop();
                if(node.pass == 0) parent.next[index] = null;
            }
        }
        return true;
    }

    public static void main(String args[]){
        Trie obj = new Trie();

        obj.insert("apple");
        obj.insert("app");
        obj.insert("application");
    
        System.out.println(obj.contains("apple"));
        System.out.println(obj.startsWith("app"));
        System.out.println(obj.countPrefix("app"));
    
        obj.delete("ap");
    
        System.out.println(obj.contains("apple"));

        System.out.println(obj.contains("app"));         // true
System.out.println(obj.contains("application")); // true
System.out.println(obj.countPrefix("app"));       // 2
System.out.println(obj.delete("ap"));          // false
    }
}
