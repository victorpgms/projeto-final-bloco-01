package loja_parafusos.repository;

import loja_parafusos.model.Produto;

public interface Repository {

	// CRUD
	public void listarTodos();

	public void cadastrar(Produto produto);

	public void procurarPorId(int id);

	public void atualizar(Produto produto);

	public void deletar(int id);

	public void listarPorNome(String Nome);

}
