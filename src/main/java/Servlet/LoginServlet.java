package Servlet;

import Model.*;
import DAO.*;
import com.google.gson.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws IOException {
        Gson gson = new Gson();
        JsonObject jsonObject = new JsonObject();
        try {
            Login login = gson.fromJson(request.getReader(), Login.class);
            jsonObject = LoginDAO.addprops(login);
            response.getWriter().write(gson.toJson(jsonObject));
        } catch (Exception e) {
            jsonObject.addProperty("status", "error");
            jsonObject.addProperty("message", e.getMessage());
            response.getWriter().write(gson.toJson(jsonObject));
        }
    }
}
