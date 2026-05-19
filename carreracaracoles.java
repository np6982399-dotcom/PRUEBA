package carreracaracoles;

public class carreracaracoles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int distanciaA = 0;
		int distanciaB = 0;

		int velocidadA = 5;
		int velocidadB = 1;

		int horas = 0;

		while (distanciaB <= distanciaA) {

			distanciaA = distanciaA + velocidadA;

			distanciaB = distanciaB + velocidadB;

			horas++;

			System.out.println("Hora " + horas);
			System.out.println("Caracol A: " + distanciaA + " cm");
			System.out.println("Caracol B: " + distanciaB + " cm");

			velocidadB++;
		}

		System.out.println("El Caracol B alcanzo y rebaso al Caracol A");
		System.out.println("Horas transcurridas: " + horas);
	}

}
