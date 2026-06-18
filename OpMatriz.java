import java.util.Scanner;
public class OpMatriz{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("\n");
        System.out.print("Cuantas columnas quieres que tengan las matrices: ");
        int columna = entrada.nextInt();
        System.out.print("Cuantos renglones quieres que tengan las matrices: ");
        int renglones = entrada.nextInt();
        int matriz1 [][] = new int [columna][renglones];
        int matriz2 [][] = new int [columna][renglones];
        System.out.println("\n");
        //llenado de datos matriz 1
        for(int i=0; i<columna; i++){
            for(int j=0; j<renglones; j++){
                System.out.print("Ingresa el dato de la primera matriz ["+i+"]["+j+"]: ");
                matriz1[i][j] = entrada.nextInt();
            }
        }
        System.out.println("\n");
        //llenado de datos matriz 2
        for(int k=0; k<columna; k++){
            for(int l=0; l<renglones; l++){
                System.out.print("Ingresa el dato de la segunda matriz ["+k+"]["+l+"]: ");
                matriz2[k][l] = entrada.nextInt();
            }
        }
        System.out.println("\n");
        //suma de matrices
        int matriz3 [][] = new int [columna][renglones];
        for(int a=0; a<columna; a++){
            for(int b=0; b<renglones; b++){
                matriz3[a][b] = matriz1[a][b] + matriz2[a][b];
                System.out.println("Matriz: ["+a+"]["+b+"]: "+matriz3[a][b]);
            }
        }
       //suma de la diagonal de la matriz 3
       int suma=0;
       for(int a=0; a<columna; a++){
        for(int b=0; b<renglones; b++){
            if(a==b){
                suma += matriz3[a][b];
            }
        }
       }
       System.out.println("\nLa suma de la diagonal es: "+suma);
    }
}