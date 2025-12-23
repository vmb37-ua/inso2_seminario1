package es.usal.gii.inso2.listeners;

public interface Listener {
	
	public void onStart();

	public void onProgress(int tam);

	public void onFinish(int code);

}
