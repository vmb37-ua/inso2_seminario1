package es.usal.gii.inso2;

import es.usal.gii.inso2.main.ManejadorDeServicio;
import es.usal.gii.inso2.listeners.Listener;
import es.usal.gii.inso2.BarraDeProgreso1;

public class Cliente {
	
	ManejadorDeServicio servidor;
	Listener barra;
	
	public Listener getBarra() {
		return barra;
	}

	public void setBarra(Listener barra) {
		this.barra = barra;
	}

	public Cliente() {
		servidor =  new ManejadorDeServicio();
	}
	
	public void llamarServicio(int tam) {
		System.out.println("[CLIENTE] Llamo al servicio");
		servidor.manejarServicio(tam, barra);
		System.out.println("[CLIENTE] Ya estoy disponible");
	}
}
