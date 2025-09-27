package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

/**
 * Servlet implementation class ServletFunc1
 */
@WebServlet(name = "func2", urlPatterns = { "/func2" })
public class ServletFunc2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletFunc2() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Recuperando todos os cookies que vieram junto com a requisição
		Cookie[] conjCookies = request.getCookies();
		boolean autenticado = false;
		if(conjCookies != null)
			for(Cookie c : conjCookies) {
				if(c.getName().equals("autenticado")) {
					String valor = c.getValue();
					if(valor.length() <= 4)
						break; // cookie com valor inválido
					long tempoCookie;
					try {
						// Vou tirar o headerFake do valor do cookie. Isso deve corresponder
						// ao instante em que o cookie foi gerado
						tempoCookie = Long.parseLong(valor.substring(4));
					} catch(NumberFormatException nfe) {
						break; // cookie com valor inválido
					}
					// Calculando a diferença de agora para o tempo registrado 
					// no valor do cookie
					Date agora = new Date();
					long valorAgora = agora.getTime();
					long diferenca = valorAgora - tempoCookie; 
					// Se o cookie tiver uma diferença de 60 segundos...
					if(diferenca > 0 && diferenca < 60000)
						autenticado = true;
					break;
				}

			}
		
		// Configurando a saída
		PrintWriter out = response.getWriter();

		if(!autenticado) {
			out.println("<html>");
			out.println("<head><meta charset=\"UTF-8\"><title>Erro de Acesso</title></head>");
			out.println("<body>");
			out.println("Você não está autenticado");
			out.println("</body>");
			out.println("</html>");			
			return;
		}
		
		// Gerando a resposta para o formulário
		out.println("<html>");
		out.println("<head><meta charset=\"UTF-8\"><title>Funcionalidade 2</title></head>");
		out.println("<body>");
		out.println("Bem-vindo usuário: 'java'<br/>");
		out.println("Execução da Funcionalidade 2<br/>");
		out.println("</body>");
		out.println("</html>");
	}
}
