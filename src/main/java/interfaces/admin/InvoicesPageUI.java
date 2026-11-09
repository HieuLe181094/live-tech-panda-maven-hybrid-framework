package interfaces.admin;

public class InvoicesPageUI  {
    // Header của cột theo tên hiển thị
    public static final String COLUMN_HEADER = "xpath=//table[@id='sales_invoice_grid_table']//tr[@class='headings']//a[normalize-space()='%s']";

    // Toàn bộ ô của cột, xác định cột theo vị trí của header (dùng chung cho cả 6 cột)
    public  final static String COLUMN_CELLS =
            "xpath=//table[@id='sales_invoice_grid_table']/tbody/tr/td[count(//table[@id='sales_invoice_grid_table']//tr[@class='headings']/th[normalize-space()='%s']/preceding-sibling::th)+1]";
}
