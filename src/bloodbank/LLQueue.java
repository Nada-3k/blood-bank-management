
package bloodbank;

public class LLQueue<E> {

    static class Node<E> {

        private E element; // reference to the element stored at this node
        private Node<E> next; // reference to the subsequent node in the list

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() {
            return element;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> n) {
            next = n;
        }

        public void setelement(E element) {
            this.element = element;
        }
    }
    protected Node<E> front;
    protected Node<E> rear;
    protected int size;

    public LLQueue() { // constructor
        front = null;
        rear = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public E first() { // returns (but does not remove) the first element
        if (isEmpty()) {
            return null;
        }
        return front.getElement();
    }

    public E last() { // returns (but does not remove) the last element
        if (isEmpty()) {
            return null;
        }
        return rear.getElement();
    }

    public void enqueue(E elem) {
        Node<E> newest = new Node<E>(elem, null);
        if (isEmpty()) {
            front = newest; // special case of a previously empty queue 
        } else {
            rear.setNext(newest); // add node at the tail of the list 
        }
        rear = newest; // update the reference to the tail node 
        size++;
    }

    public E dequeue() {
        if (isEmpty()) {
            return null;
        }
        E answer = front.getElement();
        front = front.getNext();
        size--;
        if (size == 0) {
            rear = null; // the queue is now empty
        }
        return answer;
    }
 
public void displayAllPatients() {
    if (isEmpty()) {
        System.out.println("No patients in queue.");
        return;
    }
    int s = size();
    for (int i = 0; i < s; i++) {
        E e = dequeue();
        System.out.println(e);   // Patient.toString()
        enqueue(e);
    }
}

public void displayNextPatient() {
    if (isEmpty()) {
        System.out.println("No patients.");
    } else {
        Patient patient = (Patient) first();
        System.out.print("Next patient: ");
        System.out.println(patient.toString());
    }
}
   
public int countPatientsByBloodType(String bloodType) {
    if (isEmpty()) {
        return 0;
    }
    int count = 0;
    int s = size();
    for (int i = 0; i < s; i++) {
        Patient p = (Patient) dequeue();
        if (p.getBloodType().equalsIgnoreCase(bloodType)) {
            count++;
        }
        enqueue((E) p);
    }
    return count;
}

public void submitBloodRequest(Patient p) {
    enqueue((E) p);
}

public Patient findRequestByPatientId(int patientId) {
    if (isEmpty()) return null;

    int s = size();
    Patient result = null;

    for (int i = 0; i < s; i++) {
        E elem = dequeue();
        Patient p = (Patient) elem;

        if (p.getPatientId() == patientId && result == null) {
            result = p;
        }
        enqueue(elem);
    }
    return result;
}

public int countPatientsByUrgency(String urgency) {
    if (isEmpty()) return 0;

    int count = 0;
    int s = size();

    for (int i = 0; i < s; i++) {
        Patient request = (Patient) dequeue();
        if (request.getUrgencyLevel().equalsIgnoreCase(urgency)) {
            count++;
        }
        enqueue((E) request);
    }
    return count;
}

public void processNextpatient(SinglyLinkedList<Donor> donors) {
    if (isEmpty()) {
        System.out.println("No requests to process.");
        return;
    }

    System.out.println("--- Processing Next Request ---");
    Patient request = (Patient) dequeue();

    System.out.println("Request processed:");
    System.out.println(request.toString());

    System.out.println("Searching for compatible donors");
    donors.findDonorsByBloodType(request.getBloodType());

    System.out.println("------------------------------------");
}

public void remove(E e){
  if (isEmpty()) {
        System.out.println("No patients!");
        return;
  }
     int s = size();
    for (int i = 0; i < s; i++) {
    E ele = dequeue();
   if(!ele.equals(e)){
    enqueue(ele);
   }
   
    } 
    
}

public int countPByCity(String city){
int x=0; 
    if (isEmpty()) {
        System.out.println("No patients in This city.");
        return -1;   
    }
    int s = size();
  for (int i = 0; i < s; i++) {
        Patient e = (Patient)dequeue();
       if(e.getCity().equals(city)){
           x++;
       }
        enqueue((E)e);
  }
  
return x;}


}