package aisco.product.aisconews;

import aisco.program.core.Program;
import aisco.program.ProgramFactory;
import aisco.financialreport.core.FinancialReport;
import aisco.financialreport.FinancialReportFactory;
import aisco.news.core.News;
import aisco.news.NewsFactory;
import java.util.ArrayList;
import java.util.List;

public class AiscoNews {

    public static void main(String[] args) {
        System.out.println("=== Product AISCO with News ===");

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

        System.out.println("\n--- News ---");
        List<News> newsList = new ArrayList<>();

        News news1 = NewsFactory.createNews(
            "aisco.news.core.NewsImpl",
            1, "Education Program Successfully Launched",
            "We are proud to announce the successful launch of our Education Support program targeting 200 underprivileged students.",
            "02-01-2024", "Education Support", "Admin");

        News news2 = NewsFactory.createNews(
            "aisco.news.core.NewsImpl",
            2, "First Month Progress Report",
            "After one month, the Education Support program has reached 150 students and distributed learning materials.",
            "01-02-2024", "Education Support", "Budi Santoso");

        newsList.add(news1);
        newsList.add(news2);
        System.out.println(newsList);
    }
}
