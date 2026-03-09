package jcolonia.daw2025.tablasmvc;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;

public class TablaMultiplicar {
	
	public static void main (String[]args){
		Path refArchivo = Path.of("ejemplo_NIO.txt");
		//Test de utf8 y como se codifica Charset.forName("utf-8");
		
		
		
	int numMult;
	numMult = 39;
	
	try {
		Files.deleteIfExists(refArchivo);
		Path archivo = Files.createFile(refArchivo);
		PrintWriter out =
		new PrintWriter(Files.newBufferedWriter(archivo));
	
	for(int i=0;i<=10;i++) {
		out.printf("%d * %d = %d%n",numMult, i, (i*numMult));
			
		
		
		}out.close();}
	
	catch (IOException e) {
				System.err.printf("Error de escritura: %s",
						e.getLocalizedMessage());
						}
		
	}
	
	
	}

