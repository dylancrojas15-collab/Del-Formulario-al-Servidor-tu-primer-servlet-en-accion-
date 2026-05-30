

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/TemperaturaServlet")
public class TemperaturaServlet extends HttpServlet {

    
    

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
    } 

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        double temperatura = Double.parseDouble(request.getParameter("Temperatura"));
        
        String conversion = request.getParameter("conversion");
        
        ConversorTemperatura conversor = new ConversorTemperatura();
        
        double resultado = conversor.convertir(temperatura, conversion);
        
        PrintWriter out = response.getWriter();
        
         out.println("<html>");
        out.println("<head><title>Resultado</title></head>");
        out.println("<body>");

        out.println("<h2>Resultado de la Conversión</h2>");

        out.println("<p>Temperatura ingresada: "
                + temperatura + "</p>");

        out.println("<p>Resultado: "
                + resultado + "</p>");

        out.println("<a href='temperaturas.html'>Volver</a>");

        out.println("</body>");
        out.println("</html>");
    }

   
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
