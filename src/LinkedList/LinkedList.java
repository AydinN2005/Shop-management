package LinkedList;

import java.lang.reflect.Array;
import java.util.List;

//this class is a custom linked list.
//Linked list class holds methods and list of Nodes .
public class LinkedList<ListType> {
    private Node<ListType> Head;
    private int Size;
    private final Class<ListType> Type;
    //    this is Node class for holding data and next node .
    public LinkedList(Class<ListType> type) {
        this.Type = type;
    }
    // this method return head of list for search and so on
    public Node<ListType> GetHead() {
        return this.Head;
    }

    //    this method check if the list is empty or not
    public boolean IsEmpty() {
        return this.Head == null;
    }

    public void Push(ListType data) {
        Node<ListType> NewNode = new Node<ListType>();
        NewNode.SetValue(data);
        if (IsEmpty()) {
            this.Head = NewNode;
        } else {
            var current = this.Head;
            while (current.GetNext() != null) {
                current = current.GetNext();
            }
            current.SetNext(NewNode);
        }
        this.Size++;
    }

    public void ReadList() {
        var current = Head;
        while (current != null) {
            System.out.print(current.GetValue() + " --> ");
            current = current.GetNext();
        }
    }

    public void DeleteItem(ListType item) {
        if (Head == null) return;
        if (Head.GetValue().equals(item)) {
            Head = Head.GetNext();
            return;
        }

        Node<ListType> current = Head;

        while (current.GetNext() != null) {
            if (current.GetNext().GetValue().equals(item)) {
                current.SetNext(current.GetNext().GetNext());
                return;
            }
            current = current.GetNext();
        }
        this.Size++;
    }

    //  this method gives us array of list
    public ListType[] toArray() {
        @SuppressWarnings("unchecked")
        ListType[] toArrayProduct = (ListType[]) Array.newInstance(this.Type, this.Size);
        var current = this.Head;
        int counter = 0;
        while (current != null) {
            toArrayProduct[counter] = current.GetValue();
            current = current.GetNext();
            counter++;
        }
        return toArrayProduct;
    }
}
