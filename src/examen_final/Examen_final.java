package examen_final;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Examen_final {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        List<Restaurante> listaRestaurante = new ArrayList<>();
        String alimento,pregunta;
        Integer codigo,cantidad, precio, total;
        do{
        System.out.println("Ingrese un codigo:"); 
        codigo=sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese un alimento:"); 
        alimento=sc.nextLine();
        System.out.println("Ingrese la cantidad deseada:"); 
        cantidad=sc.nextInt();
        System.out.println("Ingrese el precio de los alimento:"); 
        precio=sc.nextInt(); 
        total=cantidad*precio;
        listaRestaurante.add(new Restaurante(codigo, alimento, cantidad, precio, total));
        System.out.println("Desea Repitir"); 
        pregunta=sc.next();
        }while (pregunta.equals("si"));
        for(Restaurante RestauranteVer : listaRestaurante){
            System.out.println("ID: "+RestauranteVer.getCodigo());
            System.out.println("Alimento: "+RestauranteVer.getAlimento());
            System.out.println("Cantidad: "+RestauranteVer.getCantidad());
            System.out.println("Precio: "+RestauranteVer.getPrecio());
            System.out.println("Total: "+RestauranteVer.getTotal());
            System.out.println("");
        }
    }
    
}
