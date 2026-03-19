package Actividad4Chavez;

public class Main {

	public static void main(String[] args) {
		Cliente Cliente1 = new Cliente();
		
		Cliente1.setDNI(493833883);
		Cliente1.setNombre ("Carina");
		Cliente1.setApellido("Yelma");
		Cliente1.setTeléfono(1123455432);
		Cliente1.setMail("carinayelma@gmail.com");
		Cliente1.setDirección("2473");
		Cliente1.setLocalidad("Villa soldati");
		Cliente1.setPostal(3321);
		Cliente1.setClaveDeSeguridad(4321);
		Cliente1.setClaseDeCliente('C');
		Cliente1.setTipoDeTarjeta("VISA");
		Cliente1.setSaldoEnCuenta(35000);
		Cliente1.setDeudaTarjeta(10000);
		
		System.out.println("Datos del CLIENTE:" + Cliente1.getNombre());
		
		Cliente1.mostrarResumen();
		//--------------------------
		Cliente1.CobroDeMantenimiento();
		//---------------------------
		Cliente1.InteresPorAhorros();
		//-------------------------
		Cliente1.CierreDeMes();
		
	    System.out.println("--------------------------");
		System.out.println("Cerrando la ejecucion...");
		Cliente1.mostrarResumen();
	}

}
