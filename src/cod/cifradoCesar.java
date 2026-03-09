package cod;
import java.util.*;
public class cifradoCesar {

	public static String cifrar (String texto, int desplazamiento) {
		StringBuilder resultado = new StringBuilder();
		
		for (int i =  0; i<texto.length();i++) {
			
			char c = texto.charAt(i);
			
			if(Character.isLetter(c)) {
				char base;
				if(Character.isUpperCase(c)) {
					base = 'A';
				}
				else {
					base = 'a';
				}
				char cifrado = (char) ((c - base + desplazamiento) % 26 + base);
				resultado.append(cifrado);
			}else {
				resultado.append (c); 
			}
		}
		return resultado.toString();
	}
	
	public static String descifrar (String texto, int desplazamiento) {
		return cifrar(texto, 26 - (desplazamiento % 26));
	}
	
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce el texto");
		String texto = sc.nextLine();
		
		System.out.println("Introduce cuanto quieres desplazar: ");
		int desplazamiento = sc.nextInt();
		
		String textoCifrado = cifrar (texto, desplazamiento);
		String textoDescifrado = descifrar(textoCifrado, desplazamiento);
		
		System.out.println("Texto original: "+texto);
		System.out.println("Texto cifrado: " +textoCifrado);
		System.out.println("Texto descifrado: "+textoDescifrado);
		
		sc.close();
	}
	
}
