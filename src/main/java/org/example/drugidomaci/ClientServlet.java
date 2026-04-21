package org.example.drugidomaci;

import org.example.drugidomaci.domain.TotalOrders;

import java.io.*;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "clientServlet", value = "/chosen_foods")
public class ClientServlet extends HttpServlet {
    private String message;
    private String passwordd;

    public void init() {
        this.passwordd = initFile("C:\\Faks\\3. godina\\6. semestar\\veb_programiranje\\DrugiDomaci\\src\\main\\resources\\password.txt");

    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        if(request.getParameter("password")==null || !request.getParameter("password").equals(passwordd) ){
            out.println("Pogresan password.");
        }else{
            out.println("Dobrodosli!");
            out.println("<br><br>");

            if (TotalOrders.getInstance().getMealAndQuantity().isEmpty()) {
                out.println("Nema porudzbina.");
            } else {

                for (Map.Entry<String, Integer> entry: TotalOrders.getInstance().getMealAndQuantity().entrySet()) {
                    String meal = entry.getKey();
                    Integer quantity = entry.getValue();

                    out.println(meal+" :"+quantity);
                }
                out.println("<form method=\"POST\">");

                out.println("<input type=\"submit\" name=\"submit\" value=\"Potvrda\"/>");
                out.println("</form>");
            }

        }
        out.println("</body></html>");
    }

    public void destroy() {
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.getSession().invalidate();
        TotalOrders.getInstance().clearAll();
        response.sendRedirect("/chosen_foods?password=password123");
    }

    private String initFile(String path)  {
        File file = new File(path);
        String pass="";
        try {
            BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(
                            new FileInputStream(file)
                    )
            );

            pass = bufferedReader.readLine();

        }catch (Exception e){
            e.printStackTrace();
        }

        System.out.println(pass);
        return pass;
    }
}