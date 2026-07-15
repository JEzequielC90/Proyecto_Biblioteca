
//imports
import java.util.Scanner;


public class proyectoCursoBiblioteca {

    //Uso del Scanner de manera global
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int opc = 0;
    
        //Arrays Admins
        //determinar cuantos Admi habrá
        // crear un array para los admis y sus contraseñas

        String[] admins = new String [1];
        String[] clavesAdmins = new String [1];

        //Arrays tiulos y sugeridos
        String[] titulos = new String [10];
        String[] generos = new String [10];
        int[] cantidades = new int[10];

        String[] titulosSugeridos =  new String[10];
        String[] generosSugeridos = new String[10];

        //Array para la lista sugerencias de titulos
        String[] proximosTitulos = new String [20];

    /*
    ---- MENU ADMINISTRADOR---
    Registro - ok
    Busqueda - ok
    Mostrar Libros - ok
    Prestar
    Devolver
    Libros Sugeridos ok
    Salir

    ---- MENU CLIENTE -----
    Busqueda
    Mostrar Libros
    Sugerir Libros
    */

        // REGISTRO DE ADMINS
        System.out.println("==== Registro de  Administrador ====");
        System.out.println();
    registroAdmins(admins, clavesAdmins);

    //======== while menu inicial =====

    while( opc != 3){
    menuPrincipal();
    opc = ejecutarOpcPrincipal(admins, clavesAdmins, titulos, generos, cantidades, 
                            titulosSugeridos, generosSugeridos, proximosTitulos);
    }
}

//---------------------------------- METODOS -------------------------

// ===== registro de Admins ====
// se tiene q usar una sola vez. 
    static void registroAdmins(String[] admins, String[] clavesAdmins){
        
        System.out.println();

        for(int i = 0; i< admins.length; i++){
            System.out.println("Ingrese el nuevo Usuario de Administrador"+ (i+1)+":");
            admins[i] = scanner.nextLine();
            
            System.out.println("ingrese Contraseña de Administrador"+ (i+1) +":");
            clavesAdmins[i] = scanner.nextLine();
        }
        System.out.println("Administrador registrado!");
        System.out.println();

    }

    //===== Menu de inicio 2 OPCIONES 1 SALIR ====
    static void menuPrincipal(){
        System.out.println("=== Menu Principal ===");
        System.out.println("1 - Ingreso Administrador");
        System.out.println("2 - Ingreso cliente");
        System.out.println("3 - Salir");
    } 

// ==== Validacion de Admins ===
    static boolean validacionAdmi(String []admins, String[] clavesAdmins){
        System.out.println("Ingreso de ADMINISTRADOR");
        System.out.println();

    String usuarioAdmi;
    String contrasenaAdmi;
    
        // ingresamos usuario y contraseña
            System.out.println("ingrese usuario");
            usuarioAdmi = scanner.nextLine();

            System.out.println("ingrese contraseña");
            contrasenaAdmi = scanner.nextLine();
            


        // valida si usuario y contraseña admi son correctos recorriendo el array
        for(int i = 0; i < admins.length; i++){
            
            if(usuarioAdmi.equals(admins[i]) && contrasenaAdmi.equals(clavesAdmins[i])){
                System.out.println("Acceso Permitido");
                System.out.println();
            return  true;
            }else{
                System.out.println(" Acceso Denegado");
                System.out.println();
            }
                
        } return false;
    }


// ==== ejecutador Menu de inicio ====
    static int ejecutarOpcPrincipal (String[] admins, String[] clavesAdmins, 
                            String[] titulos, String[] generos, int[] cantidades,
                            String[] titulosSugeridos, String[] generosSugeridos, 
                            String[] proximosTitulos){
        int opcion;
        System.out.println("Ingrese la opcion:");
        System.out.println("");
        opcion = scanner.nextInt();
        scanner.nextLine();

            switch(opcion){
            case 1: // OPC 1 MENU ADMINISTRADOR
                //pide e ingresa usuario y contraseña Admi
                // valida  los datos 
                // ejecuta menu de administrador
                // MENU de 7 opciones
                
                if(validacionAdmi(admins, clavesAdmins)){ // si validacion devuelve true ( con los datos q se ingresen una vez se inicie el metodo  usuario y contrase;a) ejecuta menu administrador
                    menuAdmi(admins, clavesAdmins, titulos, generos, cantidades,
                    titulosSugeridos, generosSugeridos, proximosTitulos);
                }else{// si es incorrecto " usuario invalido"
                    System.out.println(" -Usuario inválido- "); 
                }
                
                break;

            case 2:// OPC 2 MENU CLIENTE ( sin usuario )
                
                menuCliente(admins, clavesAdmins, titulos, 
                    generos,cantidades, titulosSugeridos, 
                    generosSugeridos, proximosTitulos);
                // ejecuta menu cliente
                //1 búsqueda de libros
                //2 mostrar lista de libros
                //3 sugerir libros ( conectada a libros sugeridos de administrador)
                //4 salir

            break;

            case 3:
                System.out.println("Finalizado");
                break;

            default:
                System.out.println( "dato invalido");
                break;
            }
            return opcion; 
    }

//********************************************************************************** */

    // ===== Metodo MENU ADMINISTRADOR
static void mostrarmenu(){
    System.out.println(" === MENU ADMINISTRADOR ===");
    System.out.println("1 - Registro");
    System.out.println("2 - Busqueda");
    System.out.println("3 - Lista de Libros en el Sistema");
    System.out.println("4 - Prestar Libro");
    System.out.println("5 - Devolver Libro");
    System.out.println("6 - Libros Sugeridos");
    System.out.println("7 - Salir al Menu anterior" );
}

//===== EJECUTA menu Administrador
    static void menuAdmi(String[] admins, String[] clavesAdmins, 
                            String[] titulos, String[] generos, int[] cantidades,
                            String[] titulosSugeridos, String[] generosSugeridos, 
                            String[] proximosTitulos){
        
        int opcionAdmin = 0;
        System.out.println("EJECUSION DE MENU ADMINISTRADOR");
        System.out.println("~~~~");
        System.out.println();
            
                while(opcionAdmin != 7){
                mostrarmenu();
                opcionAdmin = ejecutarOpcionAdmin(admins, clavesAdmins, titulos, generos, cantidades,
                            titulosSugeridos, generosSugeridos, proximosTitulos);
            }
            
    }
    
// ====== Metodo Ejecutar MENU ADMINISTRADOR
static int ejecutarOpcionAdmin(String[] admins, String[] clavesAdmins, 
                            String[] titulos, String[] generos, int[] cantidades,
                            String[] titulosSugeridos, String[] generosSugeridos, 
                            String[] proximosTitulos){
    int opcion;
    System.out.println();
    System.out.println("ingrese la Opcion deseada");
    opcion = scanner.nextInt();
    scanner.nextLine(); // limpio eel scanenr
    

    switch (opcion) {
        case 1:
            System.out.println("Registrar LIBROS");
            //registramos la cantidad de titulos deseada
            registroTitulos(titulos, generos, cantidades);
            pausa();
            break;
        case 2:
            //Busqueda de titulos
            // como desea buscar? 1/ titulo. 2/ genero.
            busqueda(titulos, generos, cantidades);
            System.out.println("--------");
            
            pausa();
            break;
        case 3:
            //mostrarLibros(titulos, generos);
            System.out.println("LISTA DE TITULOS CARGADOS: ");
            listaTitulos(titulos, generos, cantidades);
            
            pausa();
            break;
        case 4:
            //prestarLibros(titulos, generos);
            System.out.println("PRESTAR LIBRO");
            prestarLibro(titulos, generos, cantidades);
            
            pausa();
            break;
        case 5://devolverLibros(titulos, generos);
            System.out.println("DEVOLVER LIBROS");
            devolverLibros(titulos, generos, cantidades);
            pausa();
            
            break;
        case 6:// Lista de Libros Sugeridos
            proximosTitulos(titulosSugeridos,  generosSugeridos);
            pausa();
            break;
        case 7:
            System.out.println("Finalizado");
            break;
        default:
            System.err.println("Dato Invalido");
            break;
    }
    return opcion;
}

//********************************************************************************** */


//===== Metodo MENU CLIENTE
static void mostrarMenuCliente(){
    System.out.println(" === MENU CLIENTE ===");
    System.out.println("1 - Busqueda");
    System.out.println("2 - Ver lista de Libros");
    System.out.println("3 - Sugerir Libros");
    System.out.println("4 - Volver al menu Anterior");
    System.out.println();
}

static void menuCliente(String[] admins, String[] clavesAdmins,
                        String[] titulos, String[] generos, int[] cantidades,
                        String[] titulosSugeridos, String[] generosSugeridos,
                        String[] proximosTitulos){

    int opcionCliente = 0;

    while(opcionCliente != 4){

        mostrarMenuCliente();

        opcionCliente = ejecutarOpcionCliente(admins, clavesAdmins,
                            titulos, generos, cantidades,
                            titulosSugeridos, generosSugeridos,
                            proximosTitulos);
    }
}


static int ejecutarOpcionCliente(String[] admins, String[] clavesAdmins, 
                            String[] titulos, String[] generos, int[] cantidades,
                            String[] titulosSugeridos, String[] generosSugeridos, 
                            String[] proximosTitulos){
    int opcion;
    System.out.println();
    System.out.println("ingrese la Opcion deseada");
    opcion = scanner.nextInt();
    scanner.nextLine(); // limpio eel scanenr

    switch (opcion) {
        case 1:// BUSQUEDA de LIBROS
        // preguntar como quiere buscar el libro( titulo, genero, etc)
        //ejecutar metodo correspondiente
        System.out.println("Buscador");
            busqueda(titulos, generos, cantidades);
            System.out.println("--------");
            pausa();
            break;
        case 2:// MOSTRAR LIBROS cargados en el sistema
            //mostrarLibros(titulos, generos);
            System.out.println("===Lista de Libros===");
            System.out.println("");
            listaTitulos(titulos, generos, cantidades);
            pausa();
            break;
        case 3:// Se  ingresan los titulos sugeridos seguidos por su genero, autor etc
            System.out.println(" ==== Sugerencias de Libros ====");
            System.out.println();
            sugerenciasLibros(titulosSugeridos, generosSugeridos);
            System.out.println("--------");
            pausa();
            break;

        default:
            System.err.println("Dato Invalido");
            break;
    }
    return opcion;
}

//********************************************************************************** */

//===== MEtodo Registro OPC 1

static void registroTitulos(String[] titulos, String[]generos,int[] cantidades ){
//debe preguntar cuantos se registraran y verificar que sea un numero y sea mayor a 0.
//una vez verificado preguntar el titulo y verificar que se ingrese un texto y q no acepte espacios en blanco.
// una vez que se confirma q se ingreso el titulo procede a ingresar el genero y cantidad

    int cant;
    System.out.println("REGISTRO DE TITULOS.");

    

    while (true) { 

        System.out.println("Cuantos titulos desea registrar? "); // pregunto cuantos se registraran
        
        if (scanner.hasNextInt()) { // si por el scanner se ingresa un INT,
                cant = scanner.nextInt();    
                scanner.nextLine();

                if (cant > 0) { // si el dato es mayor a 0
                    break;
                } else {
                    System.out.println("Debe ingresar un número mayor a 0.");
                }
        } else {
            System.out.println("Debe ingresar un número.");
            scanner.next(); // descarta la entrada inválida
        }
    }
        
    for(int i = 0; i< cant; i++){ // si se ingreso un int y es mayor a 0 recorre el for
        
        System.out.println("Ingrese el TITULO que desea agregar: ");
        titulos[i] = scanner.nextLine().trim();
        
        while (titulos[i].isEmpty()) { // isEmpty() significa vacio. si esta vacio vuelve a ingresar dato
            System.out.println("DEBE ingresar un titulo");
            System.out.println("Ingrese el TITULO que desea agregar: ");
        titulos[i] = scanner.nextLine().trim();// trim no acepta titulos con solo espacios
        }
        System.out.println("Ingrese el GENERO");
            generos[i] = scanner.nextLine();

            System.out.println("Ingrese la cantidad de ejemplares a cargar");
            cantidades[i] = scanner.nextInt();
            scanner.nextLine(); // SIEMPRE USAR LUEGO DE UN SCANEO QUE NO SEA STRING
            System.out.println("---- ----");
        
    }
    System.out.println("Registro completo");
    System.out.println("-------");
    System.out.println("");
    
}

//********************************************************************************** */


//------- metodos de BUSQUEDA OPC 2 -----------
// ------ Busqueda por titulo-----------
static int buscarTitulo(String[] titulos, String[]generos, int[] cantidades){
    // se ingresa el titulo a buscar
    // se debe verificar que el ingresado contenga parte de algun titulo cargado
    // si coinside retorna el titulo [i] de lo contrario debe retornar que no existe
    String busqueda;
    System.out.println("ingrese el titulo que busca" );
    busqueda = scanner.nextLine().trim();

        for(int i = 0; i < titulos.length; i++){

            if (titulos[i] != null && titulos[i].toLowerCase().contains(busqueda.toLowerCase())) { 
                
                
                return i;
            }   
        }
        return -1;
        // -1 porq no se encontro coincidencia

        
        
    } 

    // --------- Busqueda por GENERO----------------
static int buscarGenero(String[] titulos, String[] generos, int[] cantidades){
    String buscar;
    System.out.println("Ingrese el genero a buscar");
    buscar = scanner.nextLine();
    for(int i = 0; i < generos.length; i++){
        if (generos[i] != null && generos[i].toLowerCase().contains(buscar)) {

            return i;
        }
    }
    return -1; // -1 porq no se encontro coincidencia
}

static void busqueda(String[] titulos, String[] generos, int[] cantidades){
    int opc; // variable q uso para la opcion deseada ( 1 / titulos. 2/ generos. etc)
    int resultadoBusqueda; // variable donde voy a guardar  el return [i] del metodo de busqueda por titulo o genero

    while (true) {

        System.out.println("Ingrese la búsqueda por:");
        System.out.println("1 - Título");
        System.out.println("2 - Género");

    if (scanner.hasNextInt()) { // hasNextInt() la validacion asegura q se ingrese  un  INT

        opc = scanner.nextInt(); // 
        scanner.nextLine(); // limpia el buffer

    if (opc == 1 || opc == 2) {
            break; 
        } else {
            System.out.println("Dato inválido. Debe ingresar 1 o 2.");
        }

    } else {
        System.out.println("Debe ingresar un número.");
        scanner.nextLine(); //limpia el buffer
    }
}


    switch (opc) {
        case 1: // Busqueqda por TITULO.
            resultadoBusqueda = buscarTitulo(titulos, generos, cantidades); // variable donde se guarda el return del metodo de busqueda por titulo o genero
            if (resultadoBusqueda != -1) { // el titulo existe, 
                System.out.println( "Titulo: " + titulos[resultadoBusqueda]); // muestro el resultado guardado anteriormente  en la busqueda si esta coincide
                System.out.println("Genero " + generos[resultadoBusqueda]);
                System.out.println("Disponibles: " + cantidades[resultadoBusqueda]);
            }else{
                System.out.println("el titulo no existe");
            }
            break;
        case 2: // Busqueda por GENERO
            resultadoBusqueda = buscarGenero(titulos, generos, cantidades); // muestro el resultado guardado anteriormente  en la busqueda  si esta coincide
            if (resultadoBusqueda != -1) {
                System.out.println("Titulo: " + titulos[resultadoBusqueda]);
                System.out.println("Genero: " + generos[resultadoBusqueda]);
                System.out.println("Disponibles: " + cantidades[resultadoBusqueda]);
                
            }else{
                System.out.println("el genero no existe / no hay libros cargados");
            }
            break;
        default:
            System.out.println("Dato invalido");
            break;
    }
}

//********************************************************************************** */

// === MEtodo Mostrar Libros OPC 3
// debe mostrar la lista con los titulos los datos de lo mismo
//de lo contrario debera mostrar como "sin datos"

static void listaTitulos(String[] titulos, String[] generos, int[] cantidades){

boolean hayRegistros = false;

for(int i = 0; i< titulos.length; i++){
    if (titulos[i] != null) { // si muestra null imprime "sin datos"
        hayRegistros = true;

            System.out.println("Titulo" + (i+1) + ": " + titulos[i]);
            System.out.println("Genero: " + generos[i]);
            System.out.println("Disponibles: " + cantidades[i]);
            System.out.println("--------");
        }
    
    }
    if (hayRegistros == false ) {
        System.out.println("No hay registro");
        
    }
}
//********************************************************************************** */


// === Metodo Prestar Libros OPC 4
static  void prestarLibro(String[] titulos, String[] generos, int[] cantidades){
    String prestar;
    int respuesta;

    System.out.println("Ingresar el titulo a prestar");
    prestar = scanner.nextLine();// busco el titulo

    for(int i = 0; i < titulos.length; i++){ // si el texto ingresado coincide con algun titulo cargado
        if (titulos[i] != null && titulos[i].toLowerCase().contains(prestar.toLowerCase())) {
            System.out.println("Titulo: " + titulos[i]);
            System.out.println( "Desea prestarlo?. 1/SI. 2/NO." ); // pregunto si quiero prestarlo
            respuesta = scanner.nextInt();
            scanner.nextLine(); // limpiamos el scanner
            if (respuesta == 1) {

                if (cantidades[i] > 0) {
                    cantidades[i]--;
                    System.out.println("Libro prestado.");
                    System.out.println(" -------- ");
                    System.out.println("Titulo" + (i+1) + ": " + titulos[i]);
                    System.out.println("Genero: " + generos[i]);
                    System.out.println("Disponibles: " + cantidades[i]);
            System.out.println("--------");

                } else {
                System.out.println("no hay ejemplares");
            }
                
            }else{
                System.out.println("Cancelado");
            }
            return;
        }
        
    }
    System.out.println("el libro no esta cargado");
}
//********************************************************************************** */


// === Metodo Devolver Libros OPC 5

static void devolverLibros(String[] titulos, String[] generos, int[] cantidades){
    String devolver;
    int respuesta;

    System.out.println("Ingresar el titulo a devolver");
    devolver = scanner.nextLine();// busco el titulo

    for(int i = 0; i < titulos.length; i++){ // si el texto ingresado coincide con algun titulo cargado
        if (titulos[i] != null && titulos[i].toLowerCase().contains(devolver.toLowerCase())) {
            System.out.println("Titulo: " + titulos[i]);
            System.out.println( "Desea marcar como devuelto?. 1/SI. 2/NO." ); // pregunto si marcar como libro devuelto
            respuesta = scanner.nextInt();
            scanner.nextLine(); // limpiamos el scanner

            if (respuesta == 1) {

                    cantidades[i]++;
                    System.out.println("Libro devuelto.");
                    System.out.println(" -------- ");

                    System.out.println("Titulo" + (i+1) + ": " + titulos[i]);
                    System.out.println("Genero: " + generos[i]);
                    System.out.println("Disponibles: " + cantidades[i]);
            System.out.println("--------");

                }else{
                    System.out.println("Cancelado");
                }
                return;
            }
            
        } 
    System.out.println("el ibro no esta cargado");
}

//********************************************************************************** */

// === Metodo Libros Sugeridos OPC 6 -----------------------------
// === Metodo Lista Para Proximos Libros
//Libros que no cargaremos porq aun no lo tenemos

// Lista de LIBROS SUGERENCIAS POR LOS CLIENTES
static void sugerenciasLibros(  String[] titulosSugeridos, String[] generosSugeridos){
        System.out.println("===== Ingreso su sugerencia =====");
        System.out.println("Sugerencias por clientes");
        System.out.println();
        System.out.println();

        System.out.println("¿Cuántos libros desea sugerir?");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        if (cantidad > titulosSugeridos.length) { // si la cantidad supera el tama;o del array
            System.out.println("Excede el límite de sugerencias");
        } else {
        // SI ENTRA EN EL RANGO INICIA EL FOR

        for (int i = 0; i < cantidad; i++) {

            System.out.println("Ingrese el título:");
            titulosSugeridos[i] = scanner.nextLine();

            System.out.println("Ingrese el género:");
            generosSugeridos[i] = scanner.nextLine();
        }

        System.out.println("===== Sugerencias =====");
        // LUEGO INICIA UN NUEVO FOR PARA IMPRIMIR TODAS LAS SUGERENCIAS

            for (int i = 0; i < cantidad; i++) {
            System.out.println("Título N° " + (i + 1));
            System.out.println("Título: " + titulosSugeridos[i]);
            System.out.println("Género: " + generosSugeridos[i]);
            System.out.println("------");
            }
        }
}
//LISTA DE SUGERIDOS para el ADMINISTRADOR
//  tiene q mostrar la lista de las sugerencias hechas por los clientes
//titulo, genero, etc
static void proximosTitulos(String[] titulosSugeridos, String[] generosSugeridos){

    boolean hayRegistros = false;

for(int i = 0; i< titulosSugeridos.length; i++){
    if (titulosSugeridos[i] != null) { // si muestra null imprime "sin datos"
        hayRegistros = true;

            System.out.println("Titulo" + (i+1) + ": " + titulosSugeridos[i]);
            System.out.println("Genero: " + generosSugeridos[i]);
            System.out.println("--------");
        }
    
    }
    if (hayRegistros == false ) {
        System.out.println("No hay registro");
        
    }
}

//********************************************************************************** */
static void pausa(){
    System.out.println();
    System.out.println("Precionar Enter para continuar...");
    scanner.nextLine();
}
}