

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class ConversorTemperatura  {

    public double convertir (double temperatura, String tipo)
    {
    
    double resultado = 0 ; 
    
    
    switch(tipo){
    
        case "CF" -> resultado = (temperatura*9/5)+ 32 ;
             case "FC" -> resultado = (temperatura - 32)*5 /9 ;
            case "CK" -> resultado = temperatura + 273.15 ;
            case "KC" -> resultado = temperatura - 273.15 ;
    }
    
    return resultado;
    
    
    
    
    }
    }

    