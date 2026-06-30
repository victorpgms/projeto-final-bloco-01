package loja_parafusos.model;

public class Parafuso extends Produto{
	
	private String uso;

	
	public Parafuso(int id, int tipo, String nome, int quantidade, float preco, String uso) {
		super(id, tipo, nome, quantidade, preco);
		this.uso = uso;
	}


	//visualizar
	@Override
	public void visualizar () {
		super.visualizar();
		System.out.println("Uso do parafuso: " + uso);
	}
	
	//get e set
	public String getUso() {
		return uso;
	}


	public void setUso(String uso) {
		this.uso = uso;
	}

	
	

}
