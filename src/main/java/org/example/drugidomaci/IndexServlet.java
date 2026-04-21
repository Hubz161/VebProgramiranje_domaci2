package org.example.drugidomaci;


import org.example.drugidomaci.domain.DayAndMenu;
import org.example.drugidomaci.domain.TotalOrders;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ForkJoinPool;

@WebServlet(name = "indexServlet", value="/")
public class IndexServlet extends HttpServlet {

    private String message;
    private DayAndMenu monday;
    private DayAndMenu thusday;
    private DayAndMenu wednsday;
    private DayAndMenu thursday;
    private DayAndMenu friday;
    private ArrayList<DayAndMenu> listOfDaysAndMenus = new ArrayList<>();
    public IndexServlet(){
    }


    public void init(){
        message="Izaberite jelo za svaki dan u nedelji";

        listOfDaysAndMenus.add(this.monday = new DayAndMenu("Ponedeljak",initFile("C:\\Faks\\3. godina\\6. semestar\\veb_programiranje\\DrugiDomaci\\src\\main\\resources\\ponedeljak.txt")));
        listOfDaysAndMenus.add(this.thusday = new DayAndMenu("Utorak", initFile("C:\\Faks\\3. godina\\6. semestar\\veb_programiranje\\DrugiDomaci\\src\\main\\resources\\utorak.txt")));
        listOfDaysAndMenus.add(this.wednsday = new DayAndMenu("Sreda", initFile("C:\\Faks\\3. godina\\6. semestar\\veb_programiranje\\DrugiDomaci\\src\\main\\resources\\sreda.txt")));
        listOfDaysAndMenus.add(this.thursday = new DayAndMenu("Cetvrtak", initFile("C:\\Faks\\3. godina\\6. semestar\\veb_programiranje\\DrugiDomaci\\src\\main\\resources\\cetvrtak.txt")));
        listOfDaysAndMenus.add(this.friday = new DayAndMenu("Petak", initFile("C:\\Faks\\3. godina\\6. semestar\\veb_programiranje\\DrugiDomaci\\src\\main\\resources\\petak.txt")));
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        if(request.getSession().getAttribute("userSelectedMeals")!=null){
            out.println("Vas izbor:");
            out.println("<br><br>");
            ArrayList<DayAndMenu> list = (ArrayList<DayAndMenu>) request.getSession().getAttribute("userSelectedMeals");
            //System.out.println("ispred ulaza u for petlju za prolazak kroz cookie objekat:");
            for(int i=0; i<list.size(); i++){
                out.println(list.get(i).getDay()+": "+list.get(i).getListOFMeals().get(list.get(i).getSelectedMealIndex()));
                out.println("<br><br>");
//                out.println("<label>"+list.get(i).getDay()+": </label>");
//                out.println("<p>"+list.get(i).getListOFMeals().get(list.get(i).getSelectedMealIndex())+"</p>");
               // System.out.println(list.get(i).getListOFMeals().get(list.get(i).getSelectedMealIndex()));
            }
            out.println("</body></html>");
            return;
        }
        out.println("<h1>" + message + "</h1>");
        out.println("<form method=\"POST\">");

        int dayIndex = 0;

        for (DayAndMenu dayAndMenu : listOfDaysAndMenus) {

            out.println("<div>");
            out.println("<label>" + dayAndMenu.getDay() + ":</label>");

            out.println("<select name=\"menu_" + dayIndex + "\">");
            out.println("<option value=\"\">Select</option>");
            int cnt = 0;
            for (String meal : dayAndMenu.getListOFMeals()) {
                out.println("<option value=\"" + cnt + "\">" + meal + "</option>");
                cnt++;
            }

            out.println("</select>");
            out.println("</div>");
            out.println("<br>");

            dayIndex++;
        }

        out.println("<br><button type=\"submit\">Submit</button>");
        out.println("</form>");
        out.println("</body></html>");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        List<DayAndMenu> userSelectedMeals = new ArrayList<>();
        for(int i=0; i<listOfDaysAndMenus.size(); i++){
            String value = request.getParameter("menu_"+i);
            if(value == null || value.equals("")){
                response.getOutputStream().println("Svako polje je obavezno");
                response.setStatus(403);
                return;
            }

            int selectedOptionIndex = Integer.parseInt(value);
            DayAndMenu dayAndMenu = listOfDaysAndMenus.get(i);

            DayAndMenu forUser = new DayAndMenu(dayAndMenu.getDay(), dayAndMenu.getListOFMeals());

            String selectedOption = forUser.getListOFMeals().get(selectedOptionIndex);
            forUser.setSelectedMealIndex(selectedOptionIndex);
            //System.out.println(selectedOption);

            synchronized (TotalOrders.getInstance()){
                TotalOrders.getInstance().addToMap(selectedOption);
            }

            userSelectedMeals.add(forUser);
        }

        request.getSession().setAttribute("userSelectedMeals", userSelectedMeals);
        response.sendRedirect("/");
    }

    public void destroy(){

    }

    private ArrayList<String> initFile(String day) {
        File file = new File(day);
        ArrayList<String> listOfMeals = new ArrayList<>();
        try {
            BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(
                            new FileInputStream(file), StandardCharsets.UTF_8)
            );

            String meal;
            while((meal = bufferedReader.readLine())!=null){
                listOfMeals.add(meal);
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
//        for(String meal: listOfMeals){
//           // System.out.println(meal);
//        }
        return listOfMeals;
    }

}
