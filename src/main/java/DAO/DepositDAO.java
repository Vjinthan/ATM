package DAO;
import java.sql.*;
import com.google.gson.*;
import DbConnection.db_conn;
import Model.Deposit;
public class DepositDAO {
    public static JsonObject addProps(Deposit deposit){
        JsonObject jsonObject = new JsonObject();
        double cardNumber = 0;
        float depositAmount = 0;
        float balance = 0;
        try(Connection connection = db_conn.getConnection();) {
            String sql = "INSERT INTO deposit(card_number, deposit_amount, count_fivethousand, count_thousand, count_fivehundred, count_hundred) VALUES(?,?,?,?,?,?)";

            try(PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setDouble(1,deposit.getCard_number());
                preparedStatement.setFloat(2,deposit.getDeposit_amount());
                preparedStatement.setInt(3,deposit.getCount_fivethousand());
                preparedStatement.setInt(4,deposit.getCount_thousand());
                preparedStatement.setInt(5,deposit.getCount_fivehundred());
                preparedStatement.setInt(6,deposit.getCount_hundred());

                int rows = preparedStatement.executeUpdate();
                if (rows>0){
                    jsonObject.addProperty("status","successful");
                    jsonObject.addProperty("message","data inserted successfully");
                } else {
                    jsonObject.addProperty("status","failed");
                    jsonObject.addProperty("message","data inserted failed");
                }
                cardNumber = deposit.getCard_number();
                depositAmount = deposit.getDeposit_amount();
                sql = "SELECT balance FROM login WHERE card_number = ?";
                try(PreparedStatement preparedStatement1 = connection.prepareStatement(sql);)
                {
                    preparedStatement1.setDouble(1,cardNumber);
                    ResultSet resultSet = preparedStatement1.executeQuery();
                    if (resultSet.next()){
                        balance = resultSet.getFloat("balance");
                    } else{
                        jsonObject.addProperty("status","failed");
                        jsonObject.addProperty("message","failed to fetch data");
                    }
                }

                //Calculation part
                float currentBalance = balance + depositAmount;
                sql = "UPDATE login SET balance = ? WHERE card_number = ?";
                try(PreparedStatement preparedStatement1 = connection.prepareStatement(sql)) {
                    preparedStatement1.setFloat(1,currentBalance);
                    preparedStatement1.setDouble(2,cardNumber);

                    rows = preparedStatement1.executeUpdate();
                    if (rows>0){
                        jsonObject.addProperty("status","successful");
                        jsonObject.addProperty("message", "updated successfully");
                    } else {
                        jsonObject.addProperty("status","failed");
                        jsonObject.addProperty("message", "failed to updated");
                    }
                } catch (Exception e) {
                    jsonObject.addProperty("status","failed");
                    jsonObject.addProperty("message", e.getMessage());
                }
            } catch (Exception e) {
                jsonObject.addProperty("status","failed");
                jsonObject.addProperty("message", e.getMessage());
            }
        } catch (Exception e) {
            jsonObject.addProperty("status","failed");
            jsonObject.addProperty("message", e.getMessage());
        }
        return jsonObject;
    }
}
