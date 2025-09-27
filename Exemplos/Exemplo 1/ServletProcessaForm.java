package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "meuServlet", urlPatterns = { "/meuServlet" })
public class ServletProcessaForm extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ServletProcessaForm() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Recuperando os valores recuperados do formulário
		String inputA = request.getParameter("inputA");
		String inputB = request.getParameter("inputB");
		int a = Integer.parseInt(inputA);
		int b = Integer.parseInt(inputB);
		int soma = a + b;
		
		// Gerando a resposta para o formulário
		PrintWriter out = response.getWriter();
		out.println("<html>");
		out.println("<head><title>Resposta ao Formulário</title></head>");
		out.println("<body>Resposta = " + soma + "</body>");
		out.println("</html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
