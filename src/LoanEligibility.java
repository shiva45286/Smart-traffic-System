// Bajaj Finserv
public class LoanEligibility {
    public static void main(String[] args) {

        int salary = 30000;
        int creditScore = 720;
        int age = 30;
        boolean hasExistingLoan = false;
        boolean hasTransactionHistory = true;

        // Validation criteria
        if (salary < 0) {
            System.out.println("Invalid salary amount");
        }
        else if (creditScore <= 0) {
            System.out.println("Credit score missing");
        }
        else if (hasExistingLoan) {
            System.out.println("Loan Rejected: Applicant already has an active loan");
        }
        else if (!hasTransactionHistory) {
            System.out.println("Loan Rejected: No transaction history available");
        }
        else if (salary >= 25000 && creditScore >= 700 && age >= 21 && age <= 60) {
            System.out.println("Loan Approved");
        }
        else {
            System.out.println("Loan Rejected");
        }
    }
}

//What if credit score is missing  ?
//What if salary is negative ?
//Above code is already edited to satisfy above criteria

//EMI Category - 1) Person already having loan
//             - 2)Person havent done any transaction yet