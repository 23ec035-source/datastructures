package linear;

class Node {
	int data;
	Node next;

	public Node(int data) {

		this.data = data;

		this.next = null;

	}

}

class Method {

	static Node head = null;

	public static void insertAtBeg(int data) {

		Node newnode = new Node(data);

		if (head == null) {

			head = newnode;

			return;

		}

		newnode.next = head;

		head = newnode;

	}

	public static void insertAtEnd(int data) {

		Node newnode = new Node(data);

		if (head == null) {

			head = newnode;

			return;
		}
		Node temp = head;

		while (temp.next != null) {
			temp = temp.next;

		}
		temp.next = newnode;

	}

	public static void atPos(int data, int pos) {

		if (head == null & pos > 1) {

			System.out.println("Invalid Position");

			return;

		}

		if (pos == 1) {

			insertAtBeg(data);

			return;

		}

		Node newnode = new Node(data);

		Node temp = head;

		int count = 2;

		while (temp.next != null & count != pos) {

			count++;

			temp = temp.next;

		}

		newnode.next = temp.next;

		temp.next = newnode;

	}

	public static void display() {

		if (head == null) {

			System.out.println("The Linkes list is Empty");

		}
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
	}
}

public class Singlylinkedlist extends Method {
	public static void main(String[] args) {
		insertAtBeg(4);
		insertAtBeg(3);
		insertAtBeg(2);
		insertAtBeg(1);
		insertAtEnd(5);
		insertAtEnd(6);
		insertAtEnd(7);
		insertAtEnd(8);
		atPos(0, 1);
		atPos(10000, 10);
		atPos(1000, 8);
		atPos(100, 6);
		display();

	}

}
