/*
 * Autor: Miquel TribÓ
 * Data 7/10/25
 *
 */

/*
 * P1 -  Programació I
 * 5. Feu un programa que calcula el màxim de tres nombre enters, usant com a molt dues instruccions if.
 *
 */

/*
 * Importar la clase Scanner per permetre imputs
 * 
 *  Entrada            | Sortida
 * --------------------|------------------------
 *     5,12,8          |  12
 * 
 *
 *
 */

import java.util.*;
public class Maxf3Amb2if{
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int  num1, num2, num3;
		int max;
		
		System.out.println("Escriu el 1r numero: ");
		num1 = teclado.nextInt();

		System.out.println("Escriu el 2n numero: ");	
		num2 = teclado.nextInt();

		System.out.println("Escriu el 3r numero: ");
		num3 = teclado.nextInt();


		max = num1;

		if(num2 > num1){
		max = num2;
		}
		if(num3 > num2) {
		max = num3;
		}	
		System.out.println("El valor màxim és: " + max);
		}
}
