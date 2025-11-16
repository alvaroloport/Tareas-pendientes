import java.util.Scanner;

void main() {
    ArrayList<String> tareas = new ArrayList<String>();
    ArrayList<Integer> prioridades = new ArrayList<Integer>();
    Scanner teclado = new Scanner(System.in);

    MostrarMenu(teclado, tareas, prioridades);
}

public static void MostrarMenu(Scanner teclado, ArrayList<String> tareas, ArrayList<Integer> prioridades) {
    int seleccion;
    boolean haFinalizado = false;

    while (!haFinalizado) {
        System.out.println("Menu Principal:");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Mostrar tareas y prioridades");
        System.out.println("3. Actualizar tarea");
        System.out.println("4. Borrar tarea");
        System.out.println("5. Buscar tarea por nombre");
        System.out.println("6. Ordenar tareas por prioridad");
        System.out.println("7. Vaciar todas las tareas");
        System.out.println("8. Salir");

        seleccion = teclado.nextInt();
        switch (seleccion) {
            case 1:
                AgregarTarea(teclado, tareas, prioridades);
                break;
            case 2:
                MostrarTareas(tareas, prioridades);
                break;
            case 3:
                Actualiza(teclado, tareas, prioridades);
                break;
            case 4:
                eliminar(teclado, tareas, prioridades);
                break;
            case 5:
                buscar(teclado, tareas, prioridades);
                break;
            case 6:
                ordenar(tareas, prioridades);
                break;
            case 7:
                vaciar(tareas, prioridades);
                break;
            case 8:
                haFinalizado = true;
                break;
        }
    }
}

public static void AgregarTarea(Scanner teclado, ArrayList<String> tareas, ArrayList<Integer> prioridades) {
    System.out.print("Ingresa el nombre del tarea: ");
    String nombre = teclado.next();
    tareas.add(nombre);
    System.out.print("Ingresa la prioridad de la tarea: ");
    int prio = teclado.nextInt();
    prioridades.add(prio);
}

public static void MostrarTareas(ArrayList<String> tareas, ArrayList<Integer> prioridades) {
    for (int i=0; i<tareas.size();i++) {
        System.out.println(tareas.get(i) + ", prioridad: " + prioridades.get(i));
    }
}

public static void Actualiza(Scanner teclado, ArrayList<String> tareas, ArrayList<Integer> prioridades) {
    System.out.print("Introduce el numero del tarea a actualizar: ");
    int numero = teclado.nextInt();
    if(prioridades.contains(numero)) {
        System.out.print("Introduce la nueva tarea: ");
        String nombre = teclado.next();
        tareas.set(numero, nombre);
        System.out.print("Introduce la nueva prioridad de la tarea: ");
        int prioridad = teclado.nextInt();
        prioridades.set(numero, prioridad);
    }
}

public static void eliminar(Scanner teclado, ArrayList<String> tareas, ArrayList<Integer> prioridades) {
    System.out.print("Introduce la tarea a eliminar: ");
    String tarea = teclado.next();
    if(prioridades.contains(tarea)) {
        tareas.remove(tarea);
        prioridades.remove(tareas.indexOf(tarea));
    }
}

public static void buscar(Scanner teclado, ArrayList<String> tareas, ArrayList<Integer> prioridades) {
    System.out.print("Introduce la tarea a buscar: ");
    String tarea = teclado.next();
    if(prioridades.contains(tarea)) {
        System.out.println("Prioridad de " + tarea + ": " + prioridades.get(tareas.indexOf(tarea)));
    }
}

public static void ordenar(ArrayList<String> tareas, ArrayList<Integer> prioridades) {
    int temp;
    String tareaTemp;
    boolean swap;
    for (int i = 0; i < prioridades.size() - 1; i++) {
        swap = false;
        for (int j = 0; j < prioridades.size() - i - 1; j++) {
            if (prioridades.get(j) > prioridades.get(j + 1)) {
                temp = prioridades.get(j);
                tareaTemp = tareas.get(j);
                prioridades.set(j, prioridades.get(j + 1));
                tareas.set(j, tareas.get(j + 1));
                prioridades.set(j + 1, temp);
                tareas.set(j + 1, tareaTemp);
                swap = true;
            }
        }
        if (!swap)
            break;
    }
}

public static void vaciar(ArrayList<String> tareas, ArrayList<Integer> prioridades) {
    tareas.clear();
    prioridades.clear();
}