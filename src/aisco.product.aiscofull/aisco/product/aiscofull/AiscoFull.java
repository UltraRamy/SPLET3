package aisco.product.aiscofull;

import aisco.program.core.Program;
import aisco.program.ProgramFactory;
import aisco.financialreport.core.FinancialReport;
import aisco.financialreport.FinancialReportFactory;
import aisco.news.core.News;
import aisco.news.core.NewsComponent;
import aisco.news.NewsFactory;
import java.util.ArrayList;
import java.util.List;

public class AiscoFull {

    public static void main(String[] args) {
        System.out.println("=== Product AISCO Full (Program + Finance + Featured News) ===");

        System.out.println("\n--- Programs ---");
        List<Program> programs = new ArrayList<>();
        Program program1 = ProgramFactory.createProgram(
            "aisco.program.activity.ProgramImpl",
            1, "Education Support", "Providing education support for underprivileged children",
            "200 students", "Ministry of Education", "https://aisco.id/edu-logo");
        Program program2 = ProgramFactory.createProgram(
            "aisco.program.operational.ProgramImpl",
            2, "Office Operations", "Day-to-day operational costs", "Internal");
        programs.add(program1);
        programs.add(program2);
        System.out.println(programs);

        System.out.println("\n--- Financial Report ---");
        List<FinancialReport> incomes = new ArrayList<>();
        FinancialReport income = FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            FinancialReportFactory.createFinancialReport(
                "aisco.financialreport.core.FinancialReportImpl",
                "1", "01-01-2024", 10000000, "Corporate Donation", programs.get(0), "11000"),
            "Transfer");
        incomes.add(income);
        income.printHeader();
        System.out.println(incomes);
        int totalIncome = ((aisco.financialreport.income.FinancialReportImpl) income).total(incomes);

        List<FinancialReport> expenses = new ArrayList<>();
        FinancialReport expense = FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.expense.FinancialReportImpl",
            FinancialReportFactory.createFinancialReport(
                "aisco.financialreport.core.FinancialReportImpl",
                "10", "03-01-2024", 2000000, "School Supplies", programs.get(0), "41000"));
        expenses.add(expense);
        expense.printHeader();
        System.out.println(expenses);
        int totalExpense = ((aisco.financialreport.expense.FinancialReportImpl) expense).total(expenses);
        System.out.println("Balance: " + (totalIncome - totalExpense));

        System.out.println("\n--- Featured News ---");
        List<News> newsList = new ArrayList<>();

        NewsComponent base1 = (NewsComponent) NewsFactory.createNews(
            "aisco.news.core.NewsImpl",
            1, "Education Program Successfully Launched",
            "We are proud to announce the launch of our Education Support program.",
            "02-01-2024", "Education Support", "Admin");

        NewsComponent base2 = (NewsComponent) NewsFactory.createNews(
            "aisco.news.core.NewsImpl",
            2, "Supplies Distributed to 200 Students",
            "School supplies have been successfully distributed to all enrolled students.",
            "05-01-2024", "Education Support", "Sari Dewi");

        NewsComponent base3 = (NewsComponent) NewsFactory.createNews(
            "aisco.news.core.NewsImpl",
            3, "Operations Update Q1 2024",
            "Our operational team has completed the first quarter review successfully.",
            "01-04-2024", "Office Operations", "Admin");

        newsList.add(NewsFactory.createNews("aisco.news.featured.NewsImpl", base1, true));
        newsList.add(NewsFactory.createNews("aisco.news.featured.NewsImpl", base2, true));
        newsList.add(NewsFactory.createNews("aisco.news.featured.NewsImpl", base3, false));

        System.out.println(newsList);
    }
}
