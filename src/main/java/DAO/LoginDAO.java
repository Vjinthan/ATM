package DAO;
import DbConnection.db_conn;
import Model.Login;
import com.google.gson.JsonObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDAO {
    public static JsonObject addprops(Login login){
        JsonObject jsonObject = new JsonObject();
        String sql = "SELECT * FROM login WHERE pin_number =? AND card_number=? ";
        try(Connection connection = db_conn.getConnection();
        ){
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setFloat(1,login.getPin_number());
            preparedStatement.setDouble(2,login.getCard_number());
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                jsonObject.addProperty("status","200");
                jsonObject.addProperty("message", "successfully");
            } else {
                jsonObject.addProperty("status","failed");
                jsonObject.addProperty("message", "failed to fetch data");
            }
        } catch (Exception e) {
            jsonObject.addProperty("status","failed");
            jsonObject.addProperty("message",e.getMessage());
        }
        return jsonObject;
    }
}
