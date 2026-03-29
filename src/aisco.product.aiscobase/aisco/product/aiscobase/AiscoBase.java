package aisco.product.aiscobase;

import aisco.program.core.Program;
import aisco.program.ProgramFactory;
import aisco.financialreport.core.FinancialReport;
import aisco.financialreport.FinancialReportFactory;
import java.util.ArrayList;
import java.util.List;

public class AiscoBase {

    public static void main(String[] args) {
        System.out.println("=== Product AISCO Base (without News) ===");

        System.out.println("\n--- Programs ---");
        List<Program> programs = new ArrayList<>();
        Program program1 = ProgramFactory.createProgram(
            "aisco.program.activity.ProgramImpl",
            1, "Education Support", "Providing education support for underprivileged children",
            "200 students", "Ministry of Education", "https://aisco.id/edu-logo");
        programs.add(program1);
        System.out.println(programs);

        System.out.println("\n--- Financial Report ---");
        List<FinancialReport> incomes = new ArrayList<>();
        FinancialReport income = FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            FinancialReportFactory.createFinancialReport(
                "aisco.financialreport.core.FinancialReportImpl",
                "1", "01-01-2024", 5000000, "Donation from Budi", programs.get(0), "11000"),
            "Transfer");
        incomes.add(income);

        FinancialReport income2 = FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            FinancialReportFactory.createFinancialReport(
                "aisco.financialreport.core.FinancialReportImpl",
                "2", "05-01-2024", 2000000, "Donation from Sari", programs.get(0), "11000"),
            "Cash");
        incomes.add(income2);

        income.printHeader();
        System.out.println(incomes);
        int total = ((aisco.financialreport.income.FinancialReportImpl) income).total(incomes);
        System.out.println("Net Income: " + total);
    }
}
