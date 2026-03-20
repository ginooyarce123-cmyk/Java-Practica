
public class ejercico1<E> extends java.util.Stack{
    private java.util.Stack<Integer> aux;
	public ejercico1() {
	   super();
	   aux=new java.util.Stack<Integer>();
   }
   public void push1(int object) {
	   aux.push(object);
	   
   }
   public java.util.Stack<Integer> aux(){
	   return aux;
   }
   public java.util.Stack<Integer> impar(java.util.Stack<Integer> Cola){
	   java.util.Stack<Integer> Colanueva=new java.util.Stack<Integer>();
	   int tamaño=Cola.size();
	   for(int i=0;i<tamaño;i++) {
		   int num=Cola.pop();
		   if(num%2 !=0) {
		   Colanueva.push(num);}
	   }
	   return Colanueva;
   }
   public java.util.Stack<Integer> Invertir(java.util.Stack<Integer> Cola){
	   java.util.Stack<Integer> Colanueva=new java.util.Stack<Integer>();
	   int tamaño=Cola.size();
	   for(int i=0;i<tamaño;i++) {
		   int num=Cola.pop();
		   Colanueva.push(num);}
	   return Colanueva;
   }
   public java.util.Stack<E> Intecalar(java.util.Stack<E>Cola1,java.util.Stack<E> Cola2){
	   int tamaño=Cola1.size()+Cola2.size();
	   java.util.Stack<E> Colanueva=new java.util.Stack<E>();
	   for(int i=0;i<tamaño;i++) {
		   if(Cola2.isEmpty()==false) {
			   Colanueva.push(Cola2.pop());
		   }
		   if(Cola1.isEmpty()==false) {
			   Colanueva.push(Cola1.pop());
		   }
	   }
	   return Colanueva;
   }
   public int mayorNumero(){
		   ejercico1<Integer> Original=new ejercico1<Integer>();
		   if(aux.isEmpty()==false) {
		   int mayor=aux.pop();
		   Original.push1(mayor);
		   while (aux.isEmpty()==false) {
			   int num=aux.pop();
			   if(mayor<num) {
				   mayor=num;
			   }
			   Original.push1(num);
		   }
		   Original.Invertir(Original.aux());
		   aux=Original.aux();
		   return mayor;}
		   throw new RuntimeException("La pila está vacía");
   }
   }

