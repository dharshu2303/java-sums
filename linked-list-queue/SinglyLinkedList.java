//initial aa common aa ellathukum podrathu oru node create panna
class Node {
	int data;
	Node next;
	Node(int data) {
		this.data=data;
		this.next=null;
	}

}

//where you handle linkedlist operations
class LinkedList {
	Node head;
	//adding nodes
	void add(int data) {
		Node newNode=new Node(data);

		//first node add panna
		if(head==null) {
			head=newNode;
		}
		else {
			//first second illana move on upto last element to insert
			Node current=head;
			//second node add pannum bothu while loop exit aagum
			while(current.next!=null) {
				current=current.next;
			}
			//further nodes add panna
			current.next=newNode;
		}
	}
	void display() {
		Node current=head;
		//null ku munnadi vara iterate panna
		while(current!=null) {
			System.out.print(current.data+" => ");
			current=current.next;
		}
	}

	//insert at beg by making it as head
	void insertbeg(int data) {
		Node newNode=new Node(data);
		newNode.next=head;
		head=newNode;
	}

	void insertmid(int pos, int data) {
		Node newNode=new Node(data);
		//first node adding and making it as head
		if(pos ==1) {
			newNode.next=head;
			head=newNode;
		}
		else {
			//iterate to the node before pos
			Node current=head;
			for(int i=1; i<pos-1; i++) {
				current=current.next;
			}
			newNode.next=current.next;
			current.next=newNode;
		}
	}

	void insertend(int data) {
		Node newNode =new Node(data);
		if(head==null){
		    head=newNode;
		    return;
		}
		Node current=head;
		//iterate to the last
		while(current.next!=null) {

			current=current.next;
		}
		current.next=newNode;
	}

	//deletion
	void deletebeg() {
	    //this is the common to put in all deletion
		if(head==null) {
			return;
		}
		//making head to next node
		head=head.next;
	}

	void deletelast() {
		if(head==null) {
			return;
		}
		//if first node means making the one node to null
		if(head.next==null) {
			head=null;
			return;
		}
		//tracing the second prev from end
		Node current=head;
		while(current.next.next!=null) {
			current=current.next;
		}
		//making the second element to point to null 40 ->null
		current.next=null;
	}

	void deletemid(int pos) {
		if(head==null) {
			return;
		}
		//first element
		if(pos==1) {
			head=head.next;
			return;
		}
		//prev node of pos
		Node current=head;
		for(int i=1; i<pos-1;i++){
		    current=current.next;
		}
		//skipping the next element
		current.next=current.next.next;
	}
}

public class Main {
    public static void main(String[] args) {
		LinkedList l1=new LinkedList();
//add
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(40);
		l1.display();
//insert
		System.out.println();
		l1.insertbeg(5);
		l1.insertmid(4,25);
		l1.insertend(50);
		l1.display();
//delete
		System.out.println();
		l1.deletebeg();
		l1.deletelast();
		l1.deletemid(3);
		l1.display();
	}
} 