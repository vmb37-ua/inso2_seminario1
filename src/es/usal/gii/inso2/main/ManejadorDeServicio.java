package es.usal.gii.inso2.main;

import java.util.Random;

import es.usal.gii.inso2.listeners.Listener;

public class ManejadorDeServicio {
	
	public void manejarServicio(int tam, Listener listener) {
		
		listener.onStart();
		
		
		Thread hilo = new Thread() {
			public void run() {
				try {
					Thread.sleep(5000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
			for(int i=tam; i>0; i--) {
				try {
					Thread.sleep(1000);
					
					listener.onProgress(i);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
			Random rand = new Random();
			int num = rand.nextInt(2);
			
			listener.onFinish(num);
			}
		};
		
		hilo.start();
		
	}

}
