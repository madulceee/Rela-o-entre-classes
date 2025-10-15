package RelacoesEntreClasses;

public class Main {

	public static void main(String[] args) {


		Universidade universidade = new Universidade ("USP");
		Estudante estudante = new Estudante ("Joao", universidade);		
		System.out.println("Estudante: " + estudante.getNome() + "/Universidade" + universidade.getNome());
	}

}
