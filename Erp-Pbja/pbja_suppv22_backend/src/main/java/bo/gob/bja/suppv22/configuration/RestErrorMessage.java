package bo.gob.bja.suppv22.configuration;

public class RestErrorMessage {
    
    private int codigo;
	private String mensaje;
	private String resultado;
		
	public RestErrorMessage(int codigo, String mensaje, String resultado) {
		super();
		this.codigo = codigo;
		this.mensaje = mensaje;
		this.resultado = resultado;
	}
	
	
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	public String getResultado() {
		return resultado;
	}
	public void setResultado(String resultado) {
		this.resultado = resultado;
	}
}
