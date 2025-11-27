package project;

import java.util.LinkedList;
import java.util.Queue;

public class ServiceQueue {
	private Queue<String> customerQueue;
	public ServiceQueue() {
     this.customerQueue = new LinkedList<>();
 }
	 public void addCustomer(String customerName) {
       customerQueue.add(customerName);
   }
	public String serveNextCustomer() {
      // poll() retrieves and removes the head, or returns null if empty
      return customerQueue.poll();
  }
	public String getQueueStatus() {
      if (customerQueue.isEmpty()) {
          return "The line is empty.";
      }
      // The toString() method of LinkedList formats this nicely
      return "In Line: " + customerQueue.toString();
  }
	 public String checkNextCustomer() {
       // peek() retrieves but does not remove, or returns null if empty
      return customerQueue.peek();
  }

}

