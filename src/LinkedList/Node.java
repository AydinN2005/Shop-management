package LinkedList;

public class Node<NodeType> {
    private NodeType Value;
    private Node<NodeType> Next;

    public void SetValue(NodeType data) {
        Value = data;
    }

    public NodeType GetValue() {
        return this.Value;
    }

    public void SetNext(Node<NodeType> node) {
        this.Next = node;
    }

    public Node<NodeType> GetNext() {
        return this.Next;
    }
}
