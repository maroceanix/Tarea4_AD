package tarea4;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;
/**
 * @author Mar
 * @version 1.0
 */

public class Tarea4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Introduzca el nombre o ruta del fichero donde desea introducir los datos del alumno: ");
		String dir=sc.nextLine();
		File f=new File(dir);
		try (DataOutputStream dataOS=new DataOutputStream(new FileOutputStream(f));){
			System.out.println("Introduzca el NIA (número identificador del alumno): ");
			dataOS.writeInt(sc.nextInt());
			sc.nextLine();
			System.out.println("Introduzca el nombre del alumno: ");
			dataOS.writeUTF(sc.nextLine());
			System.out.println("Introduzca los apellidos del alumno: ");
			dataOS.writeUTF(sc.nextLine());
			System.out.println("Curso del alumno: ");
			dataOS.writeUTF(sc.nextLine());
			System.out.println("Ciclo del alumno: ");
			dataOS.writeUTF(sc.nextLine());
			System.out.println("Grupo del alumno: ");
			dataOS.writeUTF(sc.nextLine());
			System.out.println("Género del alumno (f/m)");
			dataOS.writeChar(sc.nextLine().charAt(0));//le decimos que recoja solo el primer espacio del array de chars de nextline
			System.out.println("Año, mes, y día de nacimiento del alumno (en ese orden): ");
			dataOS.writeInt(sc.nextInt());
			dataOS.writeInt(sc.nextInt());
			dataOS.writeInt(sc.nextInt());

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
