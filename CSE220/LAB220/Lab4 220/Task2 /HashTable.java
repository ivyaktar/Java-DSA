
public class HashTable {

    //ht[] :: is the HashTable array that stores the FruitNode objects
    private FruitNode[] ht;

    //Constructor that initializes the HashTable array
	//DO NOT change this Constructor
    public HashTable(int size){
        this.ht = new FruitNode[size];
    }
    
    //This method basically prints the HashTable
    //DO NOT change this method
    public void show(){
        for(int i=0; i<ht.length; i++){
            System.out.print( i+" " );
            FruitNode n = ht[i];
            while (n!=null){
                System.out.print("('"+n.fruit[0]+"', "+n.fruit[1]+") --> ");
                n = n.next;
            }
            System.out.println();
        }
    }

    //you need to COMPLETE this method
    private int hashFunction( String key ){
        int ascii=0;
        for (int i=0;i<key.length();i++){
            if(key.length()%2==0 && i%2==0){
                ascii+=(int)key.charAt(i);

            }
            if(key.length()%2!=0 && i%2!=0){
                ascii+=(int)key.charAt(i);

            }
        }
        
        return ascii%ht.length;
    }

    //you need to COMPLETE this method
    //The insert() method will create a FruitNode using name(Key) & price(value)
	//then inserts it in the proper hashed index
    //If collision occurs resolve using the steps explained in the question
    public void insert(String key, Integer value){
        FruitNode NN=new FruitNode(key,value);

        int index=hashFunction(key);
        if(ht[index]==null){
            ht[index]=NN;
            

        }
        else{
            FruitNode temph=ht[index];
            int temptk= (int)temph.fruit[1];

            if (temptk<value){
                NN.next=temph;
                ht[index]=NN;


            }
            else{
                FruitNode tail=temph;


                while(tail.next!=null && (int)tail.next.fruit[1]>=value){
                    
                        tail=tail.next;
                    }
                    NN.next=tail.next;
                    tail.next=NN;
                    
                    
                
                    
                }
            }

    }

}

