package global_solution;

import java.util.HashMap;
import java.util.Map;

public class ControleUsuarios {

	
	private Map<String, Map<String, Object>> usuarios = new HashMap<>();
	
	public void adicionarUsuario(Usuario adcionar,int id) {
		Map<String, Object> usuario = new HashMap<>();
		
		usuario.put("Nome", adcionar.getNome());
		usuario.put("Email", adcionar.getEmail());
		usuario.put("Área de interesse", adcionar.getAreaInteresse());
		usuario.put("Experiência", adcionar.getExperiencia());
		usuario.put("Senha", adcionar.getSenha());
		usuario.put("ID", id);
		
		usuarios.put(adcionar.getEmail(), usuario);
	}
	
	
	public boolean comparar(String email, String senha) {
		boolean flag;
		Map<String, Object> usuario = usuarios.get(email);
		
		if(usuario != null && usuario.get("Senha").equals(senha)) {
			flag = true;
		}
		else {
			flag = false;
			System.out.println("Email ou senha incorretos.");
		}
		return flag;
	}
	
	public Object pegarNome(String email){
		Map<String, Object> usuario = usuarios.get(email);
		return usuario.get("Nome");
	}
	
	public Object pegarID(String email) {
		Map<String, Object> usuario = usuarios.get(email);
		return usuario.get("ID");
	}
}
