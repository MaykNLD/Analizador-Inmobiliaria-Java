package com.inmobiliaria.core;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;


public class MetodosInmobiliaria {
	
	final static String path = "./res/provincias.txt";
	final static ArrayList<String> lstProvincias = new ArrayList<>();
	final static ArrayList<String> lstProvinciasPrecio = new ArrayList<>();
	
	public static void mostrarProvincias() {
		File f = new File(path);
		Scanner lector;
		
		try {
			
			if(!f.exists()) {
				System.err.println("ERROR: Archivo no existe.");
			}
			
			if(f.exists()) {
			lector = new Scanner(f);
			

	            while (lector.hasNextLine()) {
	                String[] trozosLinea = (lector.nextLine()).split(",");
	                
	      
	                String prov = trozosLinea[0];
	                String prec = trozosLinea[1];
	                String prec2 = trozosLinea[2];
	                String prec3 = trozosLinea[3];	                

	                lstProvincias.add(prov+ ": Primer Trimestre: "+prec+" Segundo Trimestre: "+prec2+" Tercer Trimestre: "+prec3);
              
	            }
	            
	            for (String string : lstProvincias) {
					System.out.println(string);
				}
	            
			}
			
		
		} catch (FileNotFoundException e) {
            System.out.println("Error: El fichero no existe");
        } catch (NumberFormatException e) {
            System.out.println("Error: " + e);
        }
	
	}
	
	
	public static void mediasProvincias() {	
		File f = new File(path);
		Scanner lector;
		
		try {
			
			if(!f.exists()) {
				System.err.println("ERROR: Archivo no existe.");
			}
			
			if(f.exists()) {
			lector = new Scanner(f);
			
			int nLinea = 1;

	            while (lector.hasNextLine()) {
	                String[] trozosLinea = (lector.nextLine()).split(",");
	                
	      
	                String prov = trozosLinea[0];
	                String prec = trozosLinea[1];
	                String prec2 = trozosLinea[2];
	                String prec3 = trozosLinea[3];

	                
	                float suma = Float.valueOf(prec + prec2 + prec3);
	               
	             
	                float media = suma / 3;

	                lstProvinciasPrecio.add(String.format("%.2f %s", "Media: "+media, " - Provincia"+prov ));


	                nLinea++;
	                

	            }
	            
	            for (String string : lstProvinciasPrecio) {
	            		System.out.println(string);
					
					
				}
	            
			}
			
		
		} catch (FileNotFoundException e) {
            System.out.println("Error: El fichero no existe");
        } catch (NumberFormatException e) {
            System.out.println("Error: " + e);
        }
	}
	
	public static void mediaTrimestreProvincias() {
	}
	
	public static void precioMasAltoProvincia() {		
	}


	/*
	 * try {
			
			fr = new FileReader(f);
			br = new BufferedReader(fr);
			
			String p = null;
			
			while ((p = br.readLine()) != null) {
				System.out.println(p); 
				
			
//            String prec = trozosLinea[1];

//            lstProvincias.add(p.split(","));
////            lstProvinciasPrecio.add(prec);
//            
//            for (String string : lstProvincias) {
//				System.out.println("Pro"+string);
//			}
				
			}
			
			br.close();
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	 * */
}

