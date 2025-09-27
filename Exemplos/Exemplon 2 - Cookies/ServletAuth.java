package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ServletAuth
 */
@WebServlet(name = "auth", urlPatterns = { "/auth" })
public class ServletAuth extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ServletAuth() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recuperando os valores recuperados do formulário
		String conta = request.getParameter("conta");
		String senha = request.getParameter("senha");

		// Configurando a saída
		PrintWriter out = response.getWriter();
		
		// Se a conta e senha não forem 'java', vamos considerar que 
		// houve falha no processo de autenticação
		if(!conta.equals("java") && !senha.equals("java")) {
			out.println("<html>");
			out.println("<head><meta charset=\"UTF-8\"><title>Erro de Autenticação</title></head>");
			out.println("<body>");
			out.println("Falha na Autenticação. Repita o processo<br/>");
			out.println("<a href=\"index.html\">Voltar</a>");
			out.println("</body>");
			out.println("</html>");			
			return;
		}
		
		//
		// Gerando a resposta para o formulário
		//
		
		// Pego o horário atual para montar um valor 'cifrado' para o cookie
		Date agora = new Date();
		long valor = agora.getTime();
		String headerFake = "7856";
		String valorCookie = headerFake + Long.toString(valor);
		// Crio o cookie
		Cookie autenticado = new Cookie("autenticado",valorCookie);
		// Determino que o tempo de vida do cookie é de 60s
		autenticado.setMaxAge(60); 
		// Adiciono o cookie à resposta
		response.addCookie(autenticado);
		out.println("<html>");
		out.println("<head><meta charset=\"UTF-8\"><title>Autenticação com Sucesso</title></head>");
		out.println("<body>");
		out.println("Bem-vindo usuário: 'java'<br/>");
		out.println("Menu<br/>");
		out.println("<a href=\"func1\">Acesso à Funcionalidade 1</a>");
		out.println("<a href=\"func2\">Acesso à Funcionalidade 2</a>");
		out.println("</body>");
		out.println("</html>");
	}

}
