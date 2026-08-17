import java.util.Scanner;

public class ExpenseTracker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ExpenseDAO expenseDAO = new ExpenseDAO();

        int choice = 0;

        do {

            System.out.println("\n===== Smart Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Update Expense");
            System.out.println("5. Delete Expense");
            System.out.println("6. Category-wise Summary");
            System.out.println("7. Monthly Expense");
            System.out.println("8. Highest Expense");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            // MENU INPUT VALIDATION
            if (!scanner.hasNextInt()) {

                System.out.println(
                    "Invalid input! Please enter a number from 1 to 9."
                );

                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // ADD
                case 1:

                    System.out.print("Enter Expense ID: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid Expense ID!");
                        scanner.nextLine();
                        break;
                    }

                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Amount: ");

                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        scanner.nextLine();
                        break;
                    }

                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter Category: ");
                    String category = scanner.nextLine().trim();

                    if (category.isEmpty()) {
                        System.out.println("Category cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Description: ");
                    String description = scanner.nextLine().trim();

                    if (description.isEmpty()) {
                        System.out.println("Description cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = scanner.nextLine().trim();

                    if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                        System.out.println(
                            "Invalid date format! Use YYYY-MM-DD."
                        );
                        break;
                    }

                    Expense expense = new Expense(
                        id,
                        amount,
                        category,
                        description,
                        date
                    );

                    expenseDAO.addExpense(expense);

                    break;


                // VIEW
                case 2:

                    expenseDAO.viewExpenses();

                    break;


                // SEARCH
                case 3:

                    System.out.print("Enter category to search: ");

                    String searchCategory = scanner.nextLine().trim();

                    if (searchCategory.isEmpty()) {
                        System.out.println("Category cannot be empty!");
                        break;
                    }

                    expenseDAO.searchByCategory(searchCategory);

                    break;


                // UPDATE
                case 4:

                    System.out.print("Enter Expense ID to update: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid Expense ID!");
                        scanner.nextLine();
                        break;
                    }

                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter new amount: ");

                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        scanner.nextLine();
                        break;
                    }

                    double newAmount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter new category: ");
                    String newCategory = scanner.nextLine().trim();

                    if (newCategory.isEmpty()) {
                        System.out.println("Category cannot be empty!");
                        break;
                    }

                    System.out.print("Enter new description: ");
                    String newDescription = scanner.nextLine().trim();

                    if (newDescription.isEmpty()) {
                        System.out.println("Description cannot be empty!");
                        break;
                    }

                    System.out.print("Enter new date (YYYY-MM-DD): ");
                    String newDate = scanner.nextLine().trim();

                    if (!newDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
                        System.out.println(
                            "Invalid date format! Use YYYY-MM-DD."
                        );
                        break;
                    }

                    expenseDAO.updateExpense(
                        updateId,
                        newAmount,
                        newCategory,
                        newDescription,
                        newDate
                    );

                    break;


                // DELETE
                case 5:

                    System.out.print("Enter Expense ID to delete: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid Expense ID!");
                        scanner.nextLine();
                        break;
                    }

                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    expenseDAO.deleteExpense(deleteId);

                    break;


                // CATEGORY-WISE SUMMARY
                case 6:

                    expenseDAO.categoryWiseSummary();

                    break;


                // MONTHLY EXPENSE
                case 7:

                    System.out.print("Enter month (YYYY-MM): ");

                    String month = scanner.nextLine().trim();

                    if (!month.matches("\\d{4}-\\d{2}")) {
                        System.out.println(
                            "Invalid month format! Use YYYY-MM."
                        );
                        break;
                    }

                    expenseDAO.monthlyExpense(month);

                    break;


                // HIGHEST EXPENSE
                case 8:

                    expenseDAO.highestExpense();

                    break;


                // EXIT
                case 9:

                    System.out.println(
                        "Thank you for using Smart Expense Tracker!"
                    );

                    break;


                default:

                    System.out.println(
                        "Invalid choice. Please enter 1 to 9."
                    );
            }

        } while (choice != 9);
         scanner.close();
    }
}