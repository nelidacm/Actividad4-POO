package Actividad4Chavez;

public class Cliente {
	
		//Identidad
		int DNI;
		String Nombre , Apellido;
		
		//Contacto
		double Teléfono;
		String Mail;
		String Dirección; 
		String Localidad;
	    int Postal;
	    
	    //Seguridad
	    int ClaveDeSeguridad; //(un número secreto).
	    
	    //Categoría
	     char ClaseDeCliente; //(puede ser 'A', 'B', 'C', 'D' o 'E')
	     //Tarjeta
	     String TipoDeTarjeta; //(VISA o MASTER) y el número de la tarjeta.
	    
	     //Billetera
	     double saldoEnCuenta; // Es la plata que el cliente tiene depositada.
	     double deudaTarjeta; // Es lo que el cliente gastó comprando cosas.
	     
	     //constructor
		 public Cliente(int dNI, String nombre, String apellido, int teléfono, String mail, String dirección,
				String localidad, int postal, int claveDeSeguridad, char claseDeCliente, String tipoDeTarjeta,
				double saldoEnCuenta, double deudaTarjeta) {
			DNI = dNI;
			Nombre = nombre;
			Apellido = apellido;
			Teléfono = teléfono;
			Mail = mail;
			Dirección = dirección;
			Localidad = localidad;
			Postal = postal;
			ClaveDeSeguridad = claveDeSeguridad;
			ClaseDeCliente = claseDeCliente;
			TipoDeTarjeta = tipoDeTarjeta;
			this.saldoEnCuenta = saldoEnCuenta;
			this.deudaTarjeta = deudaTarjeta;
		 }
		 
		 public Cliente() {
		}

		 //Getters y Setters
		 public int getDNI() {
			 return DNI;
		 }

		 public void setDNI(int dNI) {
			 DNI = dNI;
		 }

		 public String getNombre() {
			 return Nombre;
		 }

		 public void setNombre(String nombre) {
			 Nombre = nombre;
		 }

		 public String getApellido() {
			 return Apellido;
		 }

		 public void setApellido(String apellido) {
			 Apellido = apellido;
		 }

		 public double getTeléfono() {
			 return Teléfono;
		 }

		 public void setTeléfono(int teléfono) {
			 Teléfono = teléfono;
		 }

		 public String getMail() {
			 return Mail;
		 }

		 public void setMail(String mail) {
			 Mail = mail;
		 }

		 public String getDirección() {
			 return Dirección;
		 }

		 public void setDirección(String dirección) {
			 Dirección = dirección;
		 }

		 public String getLocalidad() {
			 return Localidad;
		 }

		 public void setLocalidad(String localidad) {
			 Localidad = localidad;
		 }

		 public int getPostal() {
			 return Postal;
		 }

		 public void setPostal(int postal) {
			 Postal = postal;
		 }

		 public int getClaveDeSeguridad() {
			 return ClaveDeSeguridad;
		 }

		 public void setClaveDeSeguridad(int claveDeSeguridad) {
			 ClaveDeSeguridad = claveDeSeguridad;
		 }

		 public char getClaseDeCliente() {
			 return ClaseDeCliente;
		 }

		 public void setClaseDeCliente(char claseDeCliente) {
			 ClaseDeCliente = claseDeCliente;
		 }

		 public String getTipoDeTarjeta() {
			 return TipoDeTarjeta;
		 }

		 public void setTipoDeTarjeta(String tipoDeTarjeta) {
			 TipoDeTarjeta = tipoDeTarjeta;
		 }

		 public double getSaldoEnCuenta() {
			 return saldoEnCuenta;
		 }

		 public void setSaldoEnCuenta(double saldoEnCuenta) {
			 this.saldoEnCuenta = saldoEnCuenta;
		 }

		 public double getDeudaTarjeta() {
			 return deudaTarjeta;
		 }

		 public void setDeudaTarjeta(double deudaTarjeta) {
			 this.deudaTarjeta = deudaTarjeta;
		 }
	     
	     public void CobroDeMantenimiento() {
	    	 double Suma = (double) (5000 + deudaTarjeta);
	    	 deudaTarjeta = Suma;
		     System.out.println("--------------------------");

	    	 System.out.println("tu deuda actual es de:"+ Suma);

		}//Interés por Ahorros: Como premio por tener la plata en el banco, el banco te regala un 10% extra sobre lo que ya tenés.
	     //Multiplicar el saldoEnCuenta por 1.10.
	     
	     public void InteresPorAhorros() {
	    	 double multi = saldoEnCuenta * 1.10;
	    	 saldoEnCuenta= multi;
		     System.out.println("--------------------------");

	    	 System.out.println("Saldo en cuenta(incentivo del 10%):"+ multi);
			
		}//Cierre de Mes (Liquidación): Queremos saber el total que el cliente tiene que pagar.
	    
	     // Restar la saldoEnCuenta - deudaTarjeta. Mostrar el resultado final en pantalla con un mensaje claro.
		 public void CierreDeMes() {

	    	 double Resta = saldoEnCuenta - deudaTarjeta;
		     System.out.println("--------------------------");

	    	 System.out.println("estado de cuenta:"+Resta);
		}

	     @Override
			public String toString() {
				return "Cliente [DNI=" + DNI + ", Nombre=" + Nombre + ", Apellido=" + Apellido + ", Teléfono=" + Teléfono
						+ ", Mail=" + Mail + ", Dirección=" + Dirección + ", Localidad=" + Localidad + ", Postal=" + Postal
						+ ", ClaveDeSeguridad=" + ClaveDeSeguridad + ", ClaseDeCliente=" + ClaseDeCliente
						+ ", TipoDeTarjeta=" + TipoDeTarjeta + ", saldoEnCuenta=" + saldoEnCuenta + ", deudaTarjeta="
						+ deudaTarjeta + "]";
			}
		 public void mostrarResumen(){
			 System.out.println(toString());			
		}

		 

	

}
