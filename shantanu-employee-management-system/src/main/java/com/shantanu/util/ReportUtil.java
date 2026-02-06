package com.shantanu.util;

import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.util.CellRangeAddress;


import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.shantanu.model.Employee;

public class ReportUtil {

	public static void excelReport(List<Employee> list) {

    try (Workbook wb = new XSSFWorkbook()) {

        Sheet sheet = wb.createSheet("Employees");

        // ============================
        // MAIN HEADING
        // ============================

        Row headingRow = sheet.createRow(0);
        Cell headingCell = headingRow.createCell(0);
        headingCell.setCellValue("EMPLOYEE MANAGEMENT SYSTEM");

        CellStyle headingStyle = wb.createCellStyle();
        org.apache.poi.ss.usermodel.Font headingFont = wb.createFont();
        headingFont.setBold(true);
        headingFont.setFontHeightInPoints((short) 14);
        headingStyle.setFont(headingFont);
        headingStyle.setAlignment(HorizontalAlignment.CENTER);

        headingCell.setCellStyle(headingStyle);

        // Merge first row across 6 columns
        sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));

        // ============================
        // HEADER ROW
        // ============================

        Row header = sheet.createRow(1);

        String[] columns = {"ID", "Name", "City", "State", "Type", "Salary"};

        CellStyle headerStyle = wb.createCellStyle();
        org.apache.poi.ss.usermodel.Font headerFont = wb.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);

        for (int i = 0; i < columns.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(columns[i]);
            cell.setCellStyle(headerStyle);
        }

        // ============================
        // DATA ROWS
        // ============================

        int rowNum = 2;

        for (Employee e : list) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(e.getId());
            row.createCell(1).setCellValue(e.getName());
            row.createCell(2).setCellValue(e.getCity());
            row.createCell(3).setCellValue(e.getState());
            row.createCell(4).setCellValue(e.getEmployeeType());
            row.createCell(5).setCellValue(e.getSalary());
        }

        // Auto-size columns
        for (int i = 0; i < 6; i++) {
            sheet.autoSizeColumn(i);
        }

        FileOutputStream fos = new FileOutputStream("employees.xlsx");
        wb.write(fos);
        fos.close();

        System.out.println("Excel report generated.");

    } catch (Exception e) {
        e.printStackTrace();
    }
}



	public static void pdfReport(List<Employee> list) {

	    try {

	        Document doc = new Document();
	        PdfWriter.getInstance(doc, new FileOutputStream("employees.pdf"));
	        doc.open();

	        // Title
	        Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD);
	        Paragraph title = new Paragraph("Employee Report\n\n", titleFont);
	        title.setAlignment(Element.ALIGN_CENTER);
	        doc.add(title);

	        // Create table with 6 columns
	        PdfPTable table = new PdfPTable(6);
	        table.setWidthPercentage(100);

	        // Add headers
	        addHeaderCell(table, "ID");
	        addHeaderCell(table, "NAME");
	        addHeaderCell(table, "CITY");
	        addHeaderCell(table, "STATE");
	        addHeaderCell(table, "TYPE");
	        addHeaderCell(table, "SALARY");

	        // Add rows
	        for (Employee e : list) {
	            table.addCell(String.valueOf(e.getId()));
	            table.addCell(e.getName());
	            table.addCell(e.getCity());
	            table.addCell(e.getState());
	            table.addCell(e.getEmployeeType());
	            table.addCell(String.valueOf(e.getSalary()));
	        }

	        doc.add(table);
	        doc.close();

	        System.out.println("PDF report generated.");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	private static void addHeaderCell(PdfPTable table, String text) {

    Font font = new Font(Font.HELVETICA, 10, Font.BOLD);
    PdfPCell cell = new PdfPCell(new Phrase(text, font));
    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    table.addCell(cell);
}



}
