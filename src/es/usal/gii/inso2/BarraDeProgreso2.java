package es.usal.gii.inso2;

import es.usal.gii.inso2.listeners.Listener;

public class BarraDeProgreso2 implements Listener{

	@Override
	public void onStart() {
		// TODO Auto-generated method stub
		System.out.println("[BARRADEPROGRESO] onStart :: empiezo");
	}

	@Override
	public void onProgress(int tam) {
		// TODO Auto-generated method stub
		if(tam % 5 == 0) {
			System.out.println("[BARRADEPROGRESO] onProgress :: faltan "+tam);
		}
		
	}

	@Override
	public void onFinish(int code) {
		// TODO Auto-generated method stub
		System.out.println("[BARRADEPROGRESO] onFinish :: codigo "+code);
	}

}
