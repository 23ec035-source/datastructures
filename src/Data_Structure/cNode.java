package Data_Structure;

public class cNode {package Data_Structure;

public class Circular {
class methods{
	public static void insertAtbeg(int data){
		cNode node=new cNode(data);
		if(head==null) {
			head=node;
			tail=node;
			node.next=head;
			return;
		}
		else {
			node.next=head;
			head=node;
			tail.next=head;
		}
	}
	public static void display() {
		cNode temp=head;
	}
	
}
}


}
