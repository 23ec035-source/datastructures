package Data_Structure;
class Dubnode{
	int data;
	static int head,tail;
	Dubnode prev,next;
	public Dubnode(int data) {
		this.data=data;
		prev=next=null;
}
}

class Dubmethods{
	static Dubnode head,tail;
	public static void insertAtBeg(String[] args){
		Dubnode node=new Dubnode(data);
		if(head==null && tail==null) {
			head=node;
			tail=node;
//	
			node.prev=tail;
			tail.next=node;
		}
		}
	public static void display() {
		Dubnode temp=head;
		while(temp!=null) {
			System.out.println(temp.data+" ");
			temp=temp.next;
		}
	}
		}
	
public class DoublyLinkedList extends Dubmethods {
	public static void main(String[] args) {
		insertAtBeg(0);
		insertAtBeg(1);
        
}
}}
