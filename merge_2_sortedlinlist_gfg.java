class solution{
    Node sortedMerge(Node head1, Node head2) {
        Node temp1=head1,temp2=head2;
        Node dummyNode=new Node(0);
        Node res=dummyNode;
        // Base cases
        while(temp1!=null && temp2!=null){
            if(temp1.data<=temp2.data){
                res.next=temp1;
                temp1=temp1.next;
            }else{
                res.next=temp2;
                res=res.nexxt;
                temp2=temp2.next;
            }
           
        }
        if(temp1!=null){
            res.next=temp1;
        }
        if(temp2!=null){
            res.next=temp2;
        }