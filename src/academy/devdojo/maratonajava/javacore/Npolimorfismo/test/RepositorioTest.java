package academy.devdojo.maratonajava.javacore.Npolimorfismo.test;

import academy.devdojo.maratonajava.javacore.Npolimorfismo.repositorio.Repositorio;
import academy.devdojo.maratonajava.javacore.Npolimorfismo.servico.*;

public class RepositorioTest {
	public static void main(String[] args) {
		Repositorio repositorio = new RepositorioArquivo();
		repositorio.salvar();
	}
}
