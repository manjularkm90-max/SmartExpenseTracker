import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class ExpenseDAO {

    // ADD EXPENSE
    public void addExpense(Expense expense) {

        String sql = "INSERT INTO expenses " +
                     "(id, amount, category, description, expense_date) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, expense.getId());
            statement.setDouble(2, expense.getAmount());
            statement.setString(3, expense.getCategory());
            statement.setString(4, expense.getDescription());
            statement.setString(5, expense.getDate());

            statement.executeUpdate();

            System.out.println("Expense saved to MySQL successfully!");

        } catch (SQLException e) {

            System.out.println("Failed to save expense.");
            e.printStackTrace();
        }
    }


    // VIEW EXPENSES
    public void viewExpenses() {

        String sql = "SELECT * FROM expenses";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {

            System.out.println("\n----- Expenses from MySQL -----");

            boolean found = false;

            while (resultSet.next()) {

                System.out.println(
                    resultSet.getInt("id") + " | " +
                    resultSet.getDouble("amount") + " | " +
                    resultSet.getString("category") + " | " +
                    resultSet.getString("description") + " | " +
                    resultSet.getString("expense_date")
                );

                found = true;
            }

            if (!found) {
                System.out.println("No expenses found.");
            }

        } catch (SQLException e) {

            System.out.println("Failed to fetch expenses.");
            e.printStackTrace();
        }
    }


    // SEARCH BY CATEGORY
    public void searchByCategory(String category) {

        String sql = "SELECT * FROM expenses WHERE category = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, category);

            ResultSet resultSet = statement.executeQuery();

            boolean found = false;

            System.out.println("\n----- Search Results -----");

            while (resultSet.next()) {

                System.out.println(
                    resultSet.getInt("id") + " | " +
                    resultSet.getDouble("amount") + " | " +
                    resultSet.getString("category") + " | " +
                    resultSet.getString("description") + " | " +
                    resultSet.getString("expense_date")
                );

                found = true;
            }

            if (!found) {
                System.out.println("No expenses found.");
            }

        } catch (SQLException e) {

            System.out.println("Search failed.");
            e.printStackTrace();
        }
    }


    // UPDATE EXPENSE
    public void updateExpense(
            int id,
            double amount,
            String category,
            String description,
            String date) {

        String sql = "UPDATE expenses SET " +
                     "amount = ?, " +
                     "category = ?, " +
                     "description = ?, " +
                     "expense_date = ? " +
                     "WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setDouble(1, amount);
            statement.setString(2, category);
            statement.setString(3, description);
            statement.setString(4, date);
            statement.setInt(5, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println(
                    "Expense updated in MySQL successfully!"
                );
            } else {
                System.out.println(
                    "Expense ID not found in MySQL."
                );
            }

        } catch (SQLException e) {

            System.out.println("Failed to update expense.");
            e.printStackTrace();
        }
    }


    // DELETE EXPENSE
    public void deleteExpense(int id) {

        String sql = "DELETE FROM expenses WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println(
                    "Expense deleted from MySQL successfully!"
                );
            } else {
                System.out.println(
                    "Expense ID not found in MySQL."
                );
            }

        } catch (SQLException e) {

            System.out.println("Failed to delete expense.");
            e.printStackTrace();
        }
    }


    // CATEGORY-WISE SUMMARY
    public void categoryWiseSummary() {

        String sql = "SELECT category, amount FROM expenses";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {

            HashMap<String, Double> summary = new HashMap<>();

            while (resultSet.next()) {

                String category = resultSet.getString("category");
                double amount = resultSet.getDouble("amount");

                summary.put(
                    category,
                    summary.getOrDefault(category, 0.0) + amount
                );
            }

            System.out.println("\n----- Category-wise Summary -----");

            if (summary.isEmpty()) {

                System.out.println("No expenses found.");

            } else {

                for (Map.Entry<String, Double> entry : summary.entrySet()) {

                    System.out.println(
                        entry.getKey() + " : " + entry.getValue()
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                "Failed to generate category summary."
            );

            e.printStackTrace();
        }
    }


    // MONTHLY EXPENSE CALCULATION
    public void monthlyExpense(String month) {

        String sql =
            "SELECT SUM(amount) AS total " +
            "FROM expenses " +
            "WHERE DATE_FORMAT(expense_date, '%Y-%m') = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, month);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                double total = resultSet.getDouble("total");

                System.out.println("\n----- Monthly Expense -----");
                System.out.println("Month: " + month);
                System.out.println("Total Expense: " + total);
            }

        } catch (SQLException e) {

            System.out.println(
                "Failed to calculate monthly expense."
            );

            e.printStackTrace();
        }
    }


    // HIGHEST EXPENSE
    public void highestExpense() {

        String sql =
            "SELECT * FROM expenses " +
            "ORDER BY amount DESC LIMIT 1";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {

            System.out.println("\n----- Highest Expense -----");

            if (resultSet.next()) {

                System.out.println(
                    "Amount: " +
                    resultSet.getDouble("amount")
                );

                System.out.println(
                    "Category: " +
                    resultSet.getString("category")
                );

                System.out.println(
                    "Description: " +
                    resultSet.getString("description")
                );

                System.out.println(
                    "Date: " +
                    resultSet.getString("expense_date")
                );

            } else {

                System.out.println("No expenses found.");
            }

        } catch (SQLException e) {

            System.out.println(
                "Failed to find highest expense."
            );

            e.printStackTrace();
        }
    }
}