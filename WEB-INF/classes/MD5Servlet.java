import java.io.IOException;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MD5Servlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Configurar encoding para UTF-8
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        
        // Obter o texto do formulário
        String texto = request.getParameter("texto");
        
        PrintWriter out = response.getWriter();
        
        try {
            // Gerar hash MD5
            String hashMD5 = gerarMD5(texto);
            
            // Exibir resultado
            out.println("<!DOCTYPE html>");
            out.println("<html lang='pt-BR'>");
            out.println("<head>");
            out.println("    <meta charset='UTF-8'>");
            out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("    <title>Resultado - Hash MD5</title>");
            out.println("    <style>");
            out.println("        body {");
            out.println("            font-family: Arial, sans-serif;");
            out.println("            max-width: 800px;");
            out.println("            margin: 50px auto;");
            out.println("            padding: 20px;");
            out.println("            background-color: #f5f5f5;");
            out.println("        }");
            out.println("        .container {");
            out.println("            background-color: white;");
            out.println("            padding: 30px;");
            out.println("            border-radius: 10px;");
            out.println("            box-shadow: 0 2px 10px rgba(0,0,0,0.1);");
            out.println("        }");
            out.println("        h1 {");
            out.println("            color: #333;");
            out.println("            text-align: center;");
            out.println("            margin-bottom: 30px;");
            out.println("        }");
            out.println("        .result-box {");
            out.println("            background-color: #f8f9fa;");
            out.println("            border: 2px solid #e9ecef;");
            out.println("            border-radius: 8px;");
            out.println("            padding: 20px;");
            out.println("            margin: 20px 0;");
            out.println("        }");
            out.println("        .label {");
            out.println("            font-weight: bold;");
            out.println("            color: #495057;");
            out.println("            margin-bottom: 10px;");
            out.println("        }");
            out.println("        .texto-original {");
            out.println("            background-color: #e3f2fd;");
            out.println("            border: 1px solid #bbdefb;");
            out.println("            border-radius: 4px;");
            out.println("            padding: 10px;");
            out.println("            margin-bottom: 15px;");
            out.println("            word-break: break-all;");
            out.println("        }");
            out.println("        .hash-md5 {");
            out.println("            background-color: #e8f5e8;");
            out.println("            border: 1px solid #c8e6c9;");
            out.println("            border-radius: 4px;");
            out.println("            padding: 15px;");
            out.println("            font-family: 'Courier New', monospace;");
            out.println("            font-size: 18px;");
            out.println("            font-weight: bold;");
            out.println("            color: #2e7d32;");
            out.println("            text-align: center;");
            out.println("            letter-spacing: 1px;");
            out.println("        }");
            out.println("        .btn {");
            out.println("            background-color: #4CAF50;");
            out.println("            color: white;");
            out.println("            padding: 12px 30px;");
            out.println("            border: none;");
            out.println("            border-radius: 5px;");
            out.println("            cursor: pointer;");
            out.println("            font-size: 16px;");
            out.println("            text-decoration: none;");
            out.println("            display: inline-block;");
            out.println("            margin-top: 20px;");
            out.println("        }");
            out.println("        .btn:hover {");
            out.println("            background-color: #45a049;");
            out.println("        }");
            out.println("        .info {");
            out.println("            background-color: #fff3cd;");
            out.println("            border: 1px solid #ffeaa7;");
            out.println("            border-radius: 5px;");
            out.println("            padding: 15px;");
            out.println("            margin-top: 20px;");
            out.println("        }");
            out.println("    </style>");
            out.println("</head>");
            out.println("<body>");
            out.println("    <div class='container'>");
            out.println("        <h1>🔐 Resultado da Criptografia MD5</h1>");
            out.println("        ");
            out.println("        <div class='result-box'>");
            out.println("            <div class='label'>Texto Original:</div>");
            out.println("            <div class='texto-original'>" + (texto != null ? texto : "") + "</div>");
            out.println("            ");
            out.println("            <div class='label'>Hash MD5:</div>");
            out.println("            <div class='hash-md5'>" + hashMD5 + "</div>");
            out.println("        </div>");
            out.println("        ");
            out.println("        <div style='text-align: center;'>");
            out.println("            <a href='index.html' class='btn'>Gerar Novo Hash</a>");
            out.println("        </div>");
            out.println("        ");
            out.println("        <div class='info'>");
            out.println("            <strong>Informação:</strong> O hash MD5 gerado é único para este texto. ");
            out.println("            Qualquer alteração no texto original resultará em um hash completamente diferente.");
            out.println("        </div>");
            out.println("    </div>");
            out.println("</body>");
            out.println("</html>");
            
        } catch (NoSuchAlgorithmException e) {
            out.println("<h1>Erro</h1>");
            out.println("<p>Erro ao gerar hash MD5: " + e.getMessage() + "</p>");
        }
    }
    
    /**
     * Gera hash MD5 para uma string
     * @param chave String para ser criptografada
     * @return Hash MD5 em hexadecimal maiúsculo
     * @throws NoSuchAlgorithmException
     */
    public String gerarMD5(String chave) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(chave.getBytes());
        byte[] digest = md.digest();
        
        // Converter bytes para hexadecimal (substitui DatatypeConverter)
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }
}