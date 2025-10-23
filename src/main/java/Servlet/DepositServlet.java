package Servlet;

import DAO.DepositDAO;
import Model.Deposit;
import com.google.gson.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/deposit")
public class DepositServlet extends HttpServlet{
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws IOException{
        Gson gson = new Gson();
        JsonObject jsonObject = new JsonObject();
        try{
            Deposit deposit = gson.fromJson(request.getReader(), Deposit.class);
            jsonObject = DepositDAO.addProps(deposit);
            response.getWriter().write(gson.toJson(jsonObject));
        } catch (Exception e) {
            jsonObject.addProperty("status","error");
            jsonObject.addProperty("message",e.getMessage());
            response.getWriter().write(gson.toJson(jsonObject));
        }
    }
}
