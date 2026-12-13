import java.io.*;
//Abre un archivo y lee cada caracter del arhivo
class Compilador{
	public static void main(String arg[])throws IOException{
		int c,k=0,h=1,j=1;
		int simbolos[]={32,9,13,10,1310,59,40,41,48,49,50,51,52,53,54,55,56,57,65,66,67,68,69,70,71,72,73,74,75,76,77,78,79,80,81,82,83,84,85,86,87,88,89,90,97,98,99,100,101,102,103,104,105,106,107,108,109,110,111,112,113,114,115,116,117,118,119,120,121,122};//70
		String pr[]={"Inicio()","Fin()","Tiempo","Velocidad","Girar","Enciende","Apaga"};
		char num[]={'0','1','2','3','4','5','6','7','8','9'};
		
		String lexy="";
		BufferedReader entrada=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Ingresa el nombre y la extencion del archivo para analizar su contenido:");
		String archivo=entrada.readLine();
		System.out.print("\n");
		try{
			elem p,q,ultimo;
			ultimo=p=null;
			FileInputStream f=new FileInputStream(archivo);	
			while((c=f.read())!=-1){
				for(int i=0;i<simbolos.length;i++){	//Comienzo del Análisis Léxico
					if(c==simbolos[i]){
						i=simbolos.length;
						if(c!=32 && c!=9 && c!=59 && c!=13 && c!=10 && c!=1310){
							lexy=lexy+(char)c;
						}
						else{
							if(lexy!=""){
								if(p==null){
									q=new elem();
									q.token=lexy;
							 		q.numero=h;
									for(int y=0;y<pr.length;y++){
										if(pr[y].equals(lexy)){
											q.tipo="PR";
											y=pr.length;
										}
									}
									char[] mat= lexy.toCharArray();
									if(mat[0]=='('){
										for(int b=0;b<num.length;b++){
											if(mat[j]==')'){
												q.tipo="Err";
											}
											if(mat[j]==num[b]){
												if(mat[j+1]==')'){
													q.tipo="Exp";
													b=num.length;
												}
												j=j+1;
												b=0;
											}
										}
									}
							 		q.siguiente=p;
							 		ultimo=p=q;
							 		lexy="";
							 		h=h+1;
                                                        	}
                                                       		else{
									q=new elem();
									q.token=lexy;
									for(int y=0;y<pr.length;y++){
										if(pr[y].equals(lexy)){
											q.tipo="PR";
											y=pr.length;
										}
									}
									char[] mat= lexy.toCharArray();
									j=1;
									if(mat[0]=='('){
										for(int b=0;b<num.length;b++){
											if(mat[j]==')'){
												q.tipo="Err";
											}
											if(mat[j]==num[b]){
												if(mat[j+1]==')'){
													q.tipo="Exp";
													b=num.length;
												}
												j=j+1;
												b=0;
											}
										}
									}
									q.numero=h;
									q.siguiente=p.siguiente;
									p.siguiente=q;
									p=q;
									lexy="";
									h=h+1;
								}
							}
						}
					}
					else{
						k=k+1;
						if(k>=70){
							System.out.println("ERROR: No se reconoce el simbolo "+(char)c);
						}
					}
				}
				k=0;
			}
			System.out.print("\n");
			q=ultimo;
			while(q!=null){
				System.out.println(q.numero+" "+q.token+" "+q.tipo+" ");
				q=q.siguiente;
			}
			System.out.println("");
			q=ultimo;		//Comienzo del Análisis Sintáctico
			while(q!=null){
				if((q.token).equals("Inicio()")){
					System.out.println("Sintaxis correcta");
				}
				else if((q.token).equals("Tiempo")){
					if((q.siguiente.tipo).equals("Exp")){
						System.out.println("Sintaxis correcta");
					}
					else{
						System.out.println("ERROR: Palabra reservada Tiempo requiere expresion");
					}
				}
				else if((q.token).equals("Velocidad")){
					if((q.siguiente.tipo).equals("Exp")){
						System.out.println("Sintaxis correcta");
					}
					else{
						System.out.println("ERROR: Palabra reservada Velocidad requiere expresion");
					}
				}
				else if((q.token).equals("Girar")){
					if((q.siguiente.tipo).equals("Exp")){
						System.out.println("Sintaxis correcta");
					}
					else{
						System.out.println("ERROR: Palabra reservada Girar requiere expresion");
					}
				}
				else if((q.token).equals("Enciende")){
					if((q.siguiente.tipo).equals("Exp")){
						System.out.println("Sintaxis correcta");
					}
					else{
						System.out.println("ERROR: Palabra reservada Enciende requiere expresion");
					}
				}
				else if((q.token).equals("Apaga")){
					if((q.siguiente.tipo).equals("Exp")){
						System.out.println("Sintaxis correcta");
					}
					else{
						System.out.println("ERROR: Palabra reservada Apaga requiere expresion");
					}
				}
				else if((q.token).equals("Fin()")){
					System.out.println("Sintaxis correcta");
				}
				else{
					if(q.tipo=="Exp"){
							
					}
					else{
						System.out.println("ERROR: No se reconoce la palabra "+q.token);
					}
				}
				q=q.siguiente;
					
			}
		}
		catch(IOException e){
			System.out.println("EXEPCION: Archivo no encontrado"+" \nRevisar si el archivo existe");
		}
	}
}