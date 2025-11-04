public class ArrayQueue<T> implements IQueue<T> {
    //Al iniciar nos pedira implementar los metodos que no estan implementados usamos el quick fix para eso
    //Implementamos los métodos abstractos
    //Representación del arreglo
    private Object[]data;
    
    private int front;//Indicador de posición del primer dato
    
    private int rear;//Para saber en que posición va el siguiente dato
    
    private int size;//Tamaño del arreglo
    //Constructor
    public ArrayQueue(){
        this(10);
    }
    //Constructor arreglo de objetos
    public ArrayQueue(int initialCapacity){
        this.data = new Object[initialCapacity];
        this.front = 0;//Le asignamos el valor 0 al inicio, al fin y al tamaño
        this.rear = 0;
        this.size = 0;
    }

    @Override
    public T poll() {
        if(isEmpty()){
            System.out.println("No hay elementos en la Queue.");
            return null;
        }
        T result= (T) data[front];//Ubicamos el elemento a retirar
        data[front] = null;//Limpiamos elemtno en la posición front
        front = (front+1)%data.length;//Calculamos el nuevo frente (nueva posición)
        size--;//Se reduce el tamaño del Queue

        return result;//Devolvemos el elemento eliminado
    }

    @Override
    public void offer(T element) {
        //Validar si el arreglo esta lleno lo incrementamos
        //Nos colocamos en la primera posición
        this.data[rear] = element;//Agregar un nuevo elemento en rear (posición)
        this.rear = (rear+1)%data.length;//Calculo del rear, si llega al final se reinicia en 0
        //Aumentamos el tamaño
        size++;
    }

    public void offerFirst(T element) {
        ensureCapacity();
        front = (front - 1 + data.length) % data.length;
        data[front] = element;
        size++;
    }

    private void ensureCapacity() {
        if (size == data.length) {
            int newCapacity = data.length * 2;
            Object[] newArr = new Object[newCapacity];
            for (int i = 0; i < size; i++) {
                newArr[i] = data[(front + i) % data.length];
            }
            data = newArr;
            front = 0;
            rear = size;
        }
    }

    @Override
    public T peek() {
        if(isEmpty()){
            System.out.println("No hay elementos en la Queue.");
            return null;
        }
        //Regresamos la posición
        return (T) data[front];
    }

    @Override
    public void println() {
        //Modifica la instancia para imprimir y no estar modificando
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++){
            //Empieza desde el frente hasta llegar al final
            sb.append(data[(front+i)%data.length]);
            sb.append(",");
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return this.size;
    }
}