/**
 * Al principio el usuario ingresa el numero deseado.
 * En el while se encarga de ir revisando cada digito e la cantidad ingresada
 * si los digitos de la cifra contienen  3, 7, 8, 9 se consideran numeros afortunados, pero en la cantidad
 * tambien puede habier numeros no afortunados, dependiendo de que contador tenga mas sera un numero afortunado o no afortunado 
 * por ejemplo si el numero es 1378 se ira comparando  con al condicion si se encuentran los números que se pusieron ahi y como en esta ocasion estan los numeros
 * 378 sera un número afortunado por el contrario si el número ingresado es 1258 sera un numero no afortunado ya que el unico número que 
 * coincide con los afortunados es el número 8*/

import java.util.Scanner; //import Scanner de java util

public class Codigo_5 {
	//Se agrega el main 
	public static void main(String[] args) {
	    Scanner s = new Scanner(System.in);
	    System.out.print("Introduzca un número: "); //Se ponen las comillas dobles y se elimina la comilla simple
	    int ni = s.nextInt(); //cambie de String a int y de nextLine a nextInt
	    String c = String.valueOf(ni);
	    
	    int afo = 0;
	    int noAfo = 0;
	    
	    while (ni > 0) {
		  int digito = (int)(ni % 10);
	      if ((digito == 3) || (digito == 7) || (digito == 8) || (digito == 9)) {
			afo++;
	      } else {
			noAfo++;
	      }// se agrega la llave de cierre de else
		  
		  ni /= 10;
	    }//while
	    
	    if (afo > noAfo) {
	      System.out.println("El " + c + " es un número afortunado."); //Se modifico el println ya que estaba mal escrito 
	    } else {
	      System.out.println("El " + c + " no es un número afortunado.");
	    }
	}//main
}//class Codigo_5