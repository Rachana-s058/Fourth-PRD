
import java.util.Scanner;

public class StudentExpense {

    String StudentName;
    double dailyBudget;
    double foodExpense;
    double travelExpense;
    double studyExpense;
    double otherExpense;

    double calculateTotalExpense() {
        return foodExpense + travelExpense + studyExpense + otherExpense;
    }

    double calculateRemainingAmount() {
        return dailyBudget - calculateTotalExpense();
    }

    boolean isWithinBudget() {
        if (calculateTotalExpense() <= dailyBudget) {
            return true;
        } else {
            return false;
        }
    }

    double calculateExceededAmount() {
        if (calculateTotalExpense() >= dailyBudget) {
            return calculateTotalExpense() - dailyBudget;
        } else {
            return 0;
        }
    }

    String getBudgetStatus() {
        double totalExpense = calculateTotalExpense();
        if (totalExpense < dailyBudget) {
            return "Within Budget";
        } else if (totalExpense == dailyBudget) {
            return "Budget Fully Used";
        } else {
            return "Budget Exceeded";
        }
    }

    void displayExpenseReport() {
        System.out.println("Student name: " + StudentName);
        System.out.println("Daily budget: " + dailyBudget);
        System.out.println("Food Expense: " + foodExpense);
        System.out.println("Travel expense: " + travelExpense);
        System.out.println("Study Expese: " + studyExpense);
        System.out.println("Other Expense: " + otherExpense);
        System.out.println("Total Expense: " + calculateTotalExpense());

        if (isWithinBudget()) {
            System.out.println("Remaining amount: " + calculateRemainingAmount());
        } else {
            System.out.println("Exceeded amount: " + calculateExceededAmount());
        }

        System.out.println("Budget status: " + getBudgetStatus());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentExpense s1 = new StudentExpense();

        s1.StudentName = scanner.next();
        s1.dailyBudget = scanner.nextDouble();
        s1.foodExpense = scanner.nextDouble();
        s1.travelExpense = scanner.nextDouble();
        s1.studyExpense = scanner.nextDouble();
        s1.otherExpense = scanner.nextDouble();

        s1.displayExpenseReport();
        scanner.close();
    }
}
