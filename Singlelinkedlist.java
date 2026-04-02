package singlelinkedlist;
class Node{
int data;
Node next;
public Node(int data ){
this .data=data;
this.next=null;
       }
}
class slinkedlist{
Node head ;

public void insertionfirst(int item){
Node newnode=new Node(item);
newnode.next=head;
head=newnode;

}
public void append(int item){
Node n=new Node(item);
if(head == null)
    head=n;
else {

Node current=head;
while(current.next!=null)
current=current.next;
current.next=n;
     
            }
                                                }
public void insertatpostion(int item,int position){
Node newnode=new Node(item);

  if (position == 0){
  insertionfirst(item);
  return ;
  }  
 Node current =head;
 int index=0;

 while(current!=null && index<position-1) {
 current=current.next;
  index++;
 }
 
 if(current==null){
     System.out.println(" position is out of bound.");
     return;
 }
 
 newnode.next=current.next;
 current.next=newnode;
 
}
public void traverse(){
Node current=head;
while   (current != null)   {
    System.out.print(current.data + "->");
     current=current.next;
}
    System.out.println("null");
}
public void  delete(int item ){
if (head==null)
    return;

if(head.data==item){
 head =head.next;
 return;
}
Node current=head;
while(current.next!=null){
if( current.next.data == item ){
     current.next=current.next.next;
     return;
}
current=current.next;

     }
}
public void merge(slinkedlist list2 ){
        
if(head==null){
head=list2.head;  
return;   
}

Node current =head;
while (current.next!=null){
current=current.next;
}
current.next=list2.head;

          }

}

public class Singlelinkedlist {
public static void main(String[] args) {
   slinkedlist slist=new slinkedlist();
        slist.append(10);  
        slist.append(20);
        slist.append(30);
        slist.append(40);
        slist.traverse();
 slinkedlist l2=new slinkedlist();
        
         l2.append(10);
        l2.append(50);
         l2.append(60);
        l2.traverse();
 slist.merge(l2);
 slist.traverse();
          
    }
    
}