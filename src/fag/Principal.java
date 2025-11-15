package fag;

import fag.objetos.Funcionario;
import fag.objetos.Obra;
import fag.objetos.Vinculo;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;



public class Principal {
	static Scanner scan = new Scanner(System.in);
	static List <Funcionario> funcionarios = new ArrayList<>();
	static List <Obra> obras = new ArrayList<>();
	static List <Vinculo> vinculo = new ArrayList<>();

	public static void main(String[] args) {

		popularObras();
		popularFuncionarios();
		popularVinculo();
		menuPrincipal();
	}


	private static void menuPrincipal() {
		int escolha=1111111;
		do {
			System.out.println("-----Menu-----");
			System.out.println("1 - Cadastrar");
			System.out.println("2 - Listar");
			System.out.println("3 - Vincular");
			System.out.println("4 - Consultar");
			System.out.println("5 - Alterar");
			System.out.println("6 - Desvincular");
			System.out.println("7 - Excluir");
			System.out.println("0 - Sair");
			escolha = scan.nextInt();
			scan.nextLine();
			validarEscolha(escolha);
		}while(escolha != 0);

	}

	private static void validarEscolha(int escolha) {
		switch (escolha) {
		case 1:
			menuCadastro();

			break;
		case 2:
			menuListar();
			break;
		case 3:
			vincular();
			break;
		case 4:
			menuConsultar();
			
			break;
		case 5:
			menuAlterar();
			break;
		case 6:
			menuDesvincular();
			
			break;
		case 7:
			menuExcluir();
			ExcluirFuncionario();
			ExcluirObra();
			break;
		case 0:
			System.out.println("Obrigado por utilizar o sistema.👍👍");
			break;
		default:
			System.out.println("Selecione uma opção valida");
			break;
		}

	}

	
	private static void menuExcluir() {
		int escolha=1111111;
		do {
			System.out.println("-----Menu Excluir-----");
			System.out.println("1 - Excluir Funcionário");
			System.out.println("2 - Excluir Obra");
			System.out.println("0 - Voltar para o menu Principal");
			escolha = scan.nextInt();
			scan.nextLine();
			validarEscolhaExcluir(escolha);
		}while(escolha != 0);
		
	}


	private static void validarEscolhaExcluir(int escolha) {
		switch (escolha) {
		case 1:
			ExcluirFuncionario();
			break;
		case 2:
			ExcluirObra();
			break;
		case 0:
			menuPrincipal();
			break;
		default:
			System.out.println("Selecione uma opção valida");
			break;
		}
		
	}


	private static void menuDesvincular() {
		int escolha=1111111;
		do {
			System.out.println("-----Menu Desvincular-----");
			System.out.println("1 - Desvincular Obras de um Funcionário");
			System.out.println("2 - Desvincular Funcionários de uma Obra");
			System.out.println("0 - Voltar para o menu Principal");
			escolha = scan.nextInt();
			scan.nextLine();
			validarEscolhaDesvincular(escolha);
		}while(escolha != 0);
	}


	private static void validarEscolhaDesvincular(int escolha) {
		switch (escolha) {
		case 1:
			desvincularObraDeFuncionario();
			break;
		case 2:
			desvincularFuncionarioDeObra();
			break;
		case 0:
			menuPrincipal();
			break;
		default:
			System.out.println("Selecione uma opção valida");
			break;
		}
		
	}


	private static void menuAlterar() {
		int escolha=1111111;
		do {
			System.out.println("-----Menu Alterar-----");
			System.out.println("1 - Alterar salario de um Funcionário");
			System.out.println("2 - Alterar custo de uma Obra");
			System.out.println("0 - Voltar para o menu Principal");
			escolha = scan.nextInt();
			scan.nextLine();
			validarEscolhaAlterar(escolha);
		}while(escolha != 0);
		
	}


	private static void validarEscolhaAlterar(int escolha) {
		switch (escolha) {
		case 1:
			alterarSalario();
			
			break;
		case 2:
			alterCusto();
			break;
		
		case 0:
			menuPrincipal();
			break;
		default:
			System.out.println("Selecione uma opção valida");
			break;
		}
		
	}


	private static void menuConsultar() {
		int escolha=1111111;
		do {
			System.out.println("-----Menu Consulta-----");
			System.out.println("1 - Consultar Obras de um Funcionário");
			System.out.println("2 - Consultar Funcionários de uma Obra");
			System.out.println("0 - Voltar para o menu Principal");
			escolha = scan.nextInt();
			scan.nextLine();
			validarEscolhaConsulta(escolha);
		}while(escolha != 0);
		
		
	}


	private static void validarEscolhaConsulta(int escolha) {
		switch (escolha) {
		case 1:
			listarObrasPorFuncionarios();
			
			break;
		case 2:
			listarFuncionariosPorObra();
			break;
		
		case 0:
			menuPrincipal();
			break;
		default:
			System.out.println("Selecione uma opção valida");
			break;
		}
		
	}


	private static void menuListar() {
		int escolha=1111111;
		do {
			System.out.println("-----Menu Listar-----");
			System.out.println("1 - Listar Funcionário");
			System.out.println("2 - Listar Obra");
			System.out.println("0 - Voltar para o menu Principal");
			escolha = scan.nextInt();
			scan.nextLine();
			validarEscolhaListar(escolha);
		}while(escolha != 0);
		
	}


	private static void validarEscolhaListar(int escolha) {
		switch (escolha) {
		case 1:
			listarFuncionarios();
			
			break;
		case 2:
			listarObras();
			break;
		
		case 0:
			menuPrincipal();
			break;
		default:
			System.out.println("Selecione uma opção valida");
			break;
		}
		
	}


	private static void menuCadastro() {
		int escolha=1111111;
		do {
			System.out.println("-----Menu Cadastro-----");
			System.out.println("1 - Cadastrar Funcionário");
			System.out.println("2 - Cadastrar Obra");
			System.out.println("0 - Voltar para o menu Principal");
			escolha = scan.nextInt();
			scan.nextLine();
			validarEscolhaCadastara(escolha);
		}while(escolha != 0);
		
	}


	private static void validarEscolhaCadastara(int escolha) {
		switch (escolha) {
		case 1:
			cadastrarFuncionario();
			
			break;
		case 2:
			cadastrarObra();
			break;
		
		case 0:
			menuPrincipal();
			break;
		default:
			System.out.println("Selecione uma opção valida");
			break;
		}
		
	}


	private static void ExcluirObra() {
		int escolha;
		System.out.println("Selecione qual obra dejesa remover.");
		listarObras();
		escolha = scan.nextInt()-1;
		scan.nextLine();
		if (verificarSeExisteObra(obras.get(escolha).getNome())) {
			for (int i = 0; i < vinculo.size(); i++) {
				if (vinculo.get(i).getIdOb() == obras.get(escolha).getId()) {
					vinculo.remove(i);
				}
			}
			System.out.printf("Obra %s removido com sucesso.\n",obras.get(escolha).getNome());
			obras.remove(escolha);
		}else {
			System.out.println("Obra não encontrada.");
		}
	}


	private static void ExcluirFuncionario() {
		int escolha;
		System.out.println("Selecione qual funcionário dejesa remover.");
		listarFuncionarios();
		escolha = scan.nextInt()-1;
		scan.nextLine();
		if (verificarSeExisteFuncionario(funcionarios.get(escolha).getNome())) {
			for (int i = 0; i < vinculo.size(); i++) {
				if (vinculo.get(i).getIdFun()==funcionarios.get(escolha).getId()) {
					vinculo.remove(i);
				}
			}
			System.out.printf("Funcionáro %s removido com sucesso.\n",funcionarios.get(escolha).getNome());
			funcionarios.remove(escolha);
		}else {
			System.out.println("funcionário não encontrado.");
		}
		
		
	}


	private static void desvincularObraDeFuncionario() {
		int escolha;
		int op;
		int id;
		System.out.println("Escolha qual funcionário deseja remover da obra.");
		listarFuncionarios();
		escolha = scan.nextInt() -1;
		id = obras.get(escolha).getId();
		scan.nextLine();
		listaObrasDeFuncionario(escolha,id);
		System.out.println("escolha de qual obra ira remover o funcionário.");
		op= scan.nextInt()-1;
		scan.nextLine();
		
		for (int i = 0; i < vinculo.size(); i++) {
			if(vinculo.get(i).getIdFun()== id && vinculo.get(i).getIdFun()==vinculo.get(op).getIdOb()) {
				vinculo.remove(i);
			}
		}
		
	}


	private static void desvincularFuncionarioDeObra() {
		int escolha;
		int op;
		int id;
		System.out.println("Escolha qual obra deseja remover funcionario");
		listarObras();
		escolha = scan.nextInt() -1;
		id = obras.get(escolha).getId();
		scan.nextLine();
		listaFuncionariosDeObra(escolha,id);
		System.out.println("escolha qual funcionaro deseja remover da obra.");
		op= scan.nextInt()-1;
		scan.nextLine();
		
		for (int i = 0; i < vinculo.size(); i++) {
			if(vinculo.get(i).getIdOb()== id && vinculo.get(i).getIdFun()==vinculo.get(op).getIdFun()) {
				vinculo.remove(i);
			}
		}
		
	}


	private static void alterCusto() {
		int escolha;
		System.out.println("Informe qual obra deseja alterar o custo estimado.");
		listarObras();
		escolha =scan.nextInt()-1;
		scan.nextLine();
		
		System.out.printf("O custo estimado atual da obra %s é de R$%.2f.\n",obras.get(escolha).getNome(),obras.get(escolha).getCusto());
		System.out.println("Para qual valor deseja alteralo?");
		obras.get(escolha).setCusto(scan.nextDouble());
		scan.nextLine();
		
	}


	private static void alterarSalario() {
		int escolha;
		System.out.println("Informe qual colaborado que deseja alterar o salário.");
		listarFuncionarios();
		escolha =scan.nextInt()-1;
		scan.nextLine();
		
		System.out.printf("O salario atual do colaborado %s é R$%.2f.\n",funcionarios.get(escolha).getNome(),funcionarios.get(escolha).getSalario());
		System.out.println("Para qual valor deseja alteralo?");
		funcionarios.get(escolha).setSalario(scan.nextDouble());
		scan.nextLine();
		
	}


	private static void listarFuncionariosPorObra() {
		int escolha;
		int id;
		System.out.println("Escolha qual obra deseja verificar");
		listarObras();
		escolha = scan.nextInt() -1;
		id = obras.get(escolha).getId();
		scan.nextLine();
		listaFuncionariosDeObra(escolha,id);
	}


	private static void listaFuncionariosDeObra(int escolha, int id) {
		if (verificaSeExisteObraVinculada(id)) {
	        System.out.printf("A obra: %s está vinculada aos funcionários:\n",obras.get(escolha).getNome());

	        for (int i = 0; i < vinculo.size(); i++) {
	            if (vinculo.get(i).getIdOb() == id) {
	                int idFun = vinculo.get(i).getIdFun();

	                for (int j = 0; j < funcionarios.size(); j++) {
	                    Funcionario fun = funcionarios.get(j);

	                    if (fun.getId() == idFun) {
	                        System.out.printf("%d - ", j+1);
	                        fun.mostrarFuncionarios();
	                    }
	                }
	            }
	        }
		}else {
			System.out.printf("A obra: %s não está vincula a nenhum funcionari.\n",obras.get(escolha).getNome());
		}
	}


	private static boolean verificaSeExisteObraVinculada(int id) {
		for (int i = 0; i < vinculo.size(); i++) {
			if (vinculo.get(i).getIdOb()==id) {
				return true;
			}
		}
		return false;
	}


	private static void listarObrasPorFuncionarios() {
		int escolha;
		int id;
		System.out.println("Escolha qual funcionario que deseja verificar.");
		listarFuncionarios();
		escolha = scan.nextInt() -1;
		id = funcionarios.get(escolha).getId();
		scan.nextLine();
		listaObrasDeFuncionario(escolha,id);
	}


	private static void listaObrasDeFuncionario(int escolha, int id) {
		 if (verificaSeExisteFuncionarioVinculado(id)) {

		        System.out.printf("O Funcionário: %s está vinculado às obras:\n",funcionarios.get(escolha).getNome());

		        for (int i = 0; i < vinculo.size(); i++) {
		            if (vinculo.get(i).getIdFun() == id) {

		                int idObra = vinculo.get(i).getIdOb();
		                for (int j = 0; j < obras.size(); j++) {
		                    Obra ob = obras.get(j);

		                    if (ob.getId() == idObra) {
		                        System.out.printf("%d - ", j+1);
		                        ob.mostrarObras();
		                    }
		                }
		            }
		        }
		}else {
			System.out.printf("O Funsionario: %s não está vinculado a nenhuma obra.\n",funcionarios.get(escolha).getNome());
		}
	}


	private static boolean verificaSeExisteFuncionarioVinculado(int id) {
		for (int i = 0; i < vinculo.size(); i++) {
			if (vinculo.get(i).getIdFun()==id) {
				return true;
			}
		}
		return false;
	}


	private static void vincular() {
		Vinculo vin = new Vinculo();
		System.out.println("Selecione o colaborador que deseja vincular.");
		listarFuncionarios();
		vin.setIdFun(funcionarios.get(scan.nextInt() -1).getId()); 
		scan.nextLine();

		System.out.println("Selecione a obra a que deseja vincularo.");
		listarObras();
		vin.setIdOb(obras.get(scan.nextInt() -1).getId()); 
		scan.nextLine();



		if(verificarSeExisteVinculo(vin.getIdFun(),vin.getIdOb())) {
			System.out.println("Vinco já existente");
		}else {
			vinculo.add(vin);
			System.out.println("Vinculo realizado com sucesso!");
		}

	}

	private static boolean verificarSeExisteVinculo(int fun, int ob) {
		for(int i =0;i< vinculo.size();i++){
			if(vinculo.get(i).getIdFun()==fun && vinculo.get(i).getIdOb()==ob){
				return true;
			}
		}
		return false;
	}

	private static void listarFuncionarios() {
		for (int i = 0; i < funcionarios.size(); i++) {
			System.out.printf("Funcionário %d - ",i+1);
			funcionarios.get(i).mostrarFuncionarios();
		}

	}

	private static void listarObras() {
		for (int i = 0; i < obras.size(); i++) {
			System.out.printf("Obra %d - ",i+1);
			obras.get(i).mostrarObras();
		}
	}

	private static void cadastrarObra() {
		Obra obra = new Obra();

		System.out.println("Informe o nome do Obra");
		obra.setNome(scan.nextLine());

		System.out.println("Informe o enderço da Obra");
		obra.setEndereco(scan.nextLine());

		System.out.println("Informe a data de inicio da Obra no seguite modeolo dd/mm/aaaa utilizando as barras");
		obra.setDataini(scan.nextLine());

		System.out.println("Informeo custo estimado da Obra");
		obra.setCusto(scan.nextDouble());
		scan.nextLine();

		if(verificarSeExisteObra(obra.getNome())) {
			System.out.println("Obra já cadastrado");
		}else {
			obras.add(obra);
			System.out.println("Obra cadastrada com sucesso!");
		}

	}

	private static void cadastrarFuncionario() {
		Funcionario fun = new Funcionario();

		System.out.println("Informe o nome do Funcionário");
		fun.setNome(scan.nextLine());

		System.out.println("Escolha estre os cargos a baixo");
		fun.setCargo(escolherCargo());

		System.out.println("Informe o salario do Funcionário");
		fun.setSalario(scan.nextDouble());
		scan.nextLine();

		if(verificarSeExisteFuncionario(fun.getNome())){
			System.out.println("Funcionário já cadastrado");
		}else{
			funcionarios.add(fun);
			System.out.println("Funcionário cadastrado com sucesso!");
		}

	}
	private static String escolherCargo() {
		int escolha=0;
		System.out.println("1 - Gerente");
		System.out.println("2 - Supervisor");
		System.out.println("3 - Operario");
		escolha = scan.nextInt();
		scan.nextLine();

		switch (escolha) {
		case 1: {
			return "Gerente";
		}
		case 2: {
			return "Supervisor";
		}
		case 3: {
			return "Operario";
		}
		default:
			System.out.println("Opção inválida! Tente novamente.");
			return escolherCargo();
		}
	}

	private static boolean verificarSeExisteFuncionario(String nome){
		for(int i =0;i< funcionarios.size();i++){
			if(funcionarios.get(i).getNome().equals(nome)){
				return true;
			}
		}
		return false;
	}
	private static boolean verificarSeExisteObra(String nome){
		for(int i =0;i< obras.size();i++){
			if(obras.get(i).getNome().equals(nome)){
				return true;
			}
		}
		return false;
	}

	private static void popularVinculo() {
		Vinculo vinUm = new Vinculo(1,1);
		Vinculo vinDois = new Vinculo(2,1);
		Vinculo vinTres = new Vinculo(2,2);
		Vinculo vinQuatro = new Vinculo(3,2);
		Vinculo vinCinco= new Vinculo(3,1);

		vinculo.add(vinUm);
		vinculo.add(vinDois);
		vinculo.add(vinTres);
		vinculo.add(vinQuatro);
		vinculo.add(vinCinco);

	}

	private static void popularFuncionarios() {
		Funcionario funUm = new Funcionario("Roberto", "Gerente", 12600);
		Funcionario funDois = new Funcionario("Valter", "Supervisor", 5500);
		Funcionario funTres = new Funcionario("Cleber", "Operario", 2500);
		funcionarios.add(funUm);
		funcionarios.add(funDois);
		funcionarios.add(funTres);

	}

	private static void popularObras() {

		Obra obraUm = new Obra("Hospital", "rua A", "25/10/2020", 200000000);
		Obra obraDois = new Obra("Prefeitura", "rua B", "19/07/2022", 500000);
		obras.add(obraUm);
		obras.add(obraDois);

	}

}
