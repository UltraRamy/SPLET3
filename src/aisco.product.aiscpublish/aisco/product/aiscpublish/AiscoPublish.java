package aisco.product.aiscpublish;

import aisco.program.core.Program;
import aisco.program.ProgramFactory;
import aisco.financialreport.core.FinancialReport;
import aisco.financialreport.FinancialReportFactory;
import aisco.news.core.News;
import aisco.news.core.NewsComponent;
import aisco.news.NewsFactory;
import java.util.ArrayList;
import java.util.List;

public class AiscoPublish {

    public static void main(String[] args) {
        System.out.println("=== Product AISCO Publish (Program Activity + Featured News) ===");

        System.out.println("\n--- Programs ---");
        List<Program> programs = new ArrayList<>();
        Program program1 = ProgramFactory.createProgram(
            "aisco.program.activity.ProgramImpl",
            1, "Community Health Drive", "Free health screening for local communities",
            "500 participants", "Ministry of Health", "https://aisco.id/health-logo");
        Program program2 = ProgramFactory.createProgram(
            "aisco.program.activity.ProgramImpl",
            2, "Book Donation Campaign", "Collecting and distributing books to rural schools",
            "1000 books", "Local Library", "https://aisco.id/books-logo");
        programs.add(program1);
        programs.add(program2);
        System.out.println(programs);

        System.out.println("\n--- Financial Report (Income) ---");
        List<FinancialReport> incomes = new ArrayList<>();
        FinancialReport income = FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            FinancialReportFactory.createFinancialReport(
                "aisco.financialreport.core.FinancialReportImpl",
                "1", "10-02-2024", 5000000, "Book Donation Fund", programs.get(1), "11000"),
            "Transfer");
        incomes.add(income);
        income.printHeader();
        System.out.println(incomes);

        System.out.println("\n--- Featured News ---");
        List<News> newsList = new ArrayList<>();

        NewsComponent base1 = (NewsComponent) NewsFactory.createNews(
            "aisco.news.core.NewsImpl",
            1, "Health Drive Kicks Off Successfully",
            "The Community Health Drive welcomed over 500 participants on its opening day.",
            "10-02-2024", "Community Health Drive", "Admin");

        NewsComponent base2 = (NewsComponent) NewsFactory.createNews(
            "aisco.news.core.NewsImpl",
            2, "Book Donation Reaches Rural Schools",
            "Over 1000 books have been successfully delivered to 20 rural schools.",
            "15-02-2024", "Book Donation Campaign", "Budi Santoso");

        NewsComponent base3 = (NewsComponent) NewsFactory.createNews(
            "aisco.news.core.NewsImpl",
            3, "Volunteer Recruitment Open",
            "We are looking for volunteers to support our upcoming charity programs.",
            "20-02-2024", "Community Health Drive", "Admin");

        newsList.add(NewsFactory.createNews("aisco.news.featured.NewsImpl", base1, true));
        newsList.add(NewsFactory.createNews("aisco.news.featured.NewsImpl", base2, false));
        newsList.add(NewsFactory.createNews("aisco.news.featured.NewsImpl", base3, true));

        System.out.println(newsList);
    }
}
