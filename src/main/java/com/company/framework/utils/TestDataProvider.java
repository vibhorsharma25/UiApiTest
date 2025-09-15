package com.company.framework.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opencsv.CSVReader;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Test Data Provider utility class
 * Supports multiple data sources: CSV, Excel, JSON
 */
public class TestDataProvider {
    private static final Logger logger = LoggerFactory.getLogger(TestDataProvider.class);

    public static Object[][] getDataFromCsv(String fileName) {
        List<String[]> data = new ArrayList<>();
        
        try (CSVReader reader = new CSVReader(new FileReader(getResourcePath(fileName)))) {
            // Skip header row
            reader.readNext();
            
            String[] line;
            while ((line = reader.readNext()) != null) {
                data.add(line);
            }
        } catch (Exception e) {
            logger.error("Error reading CSV file: " + fileName, e);
        }
        
        return data.stream().map(row -> new Object[]{row}).toArray(Object[][]::new);
    }

    public static Object[][] getDataFromExcel(String fileName, String sheetName) {
        List<Object[]> data = new ArrayList<>();
        
        try (InputStream inputStream = TestDataProvider.class.getClassLoader()
                .getResourceAsStream("testdata/" + fileName);
             Workbook workbook = new XSSFWorkbook(inputStream)) {
            
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                logger.error("Sheet '{}' not found in file '{}'", sheetName, fileName);
                return new Object[0][0];
            }
            
            Iterator<Row> rowIterator = sheet.iterator();
            // Skip header row
            if (rowIterator.hasNext()) {
                rowIterator.next();
            }
            
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                List<Object> rowData = new ArrayList<>();
                
                for (Cell cell : row) {
                    switch (cell.getCellType()) {
                        case STRING:
                            rowData.add(cell.getStringCellValue());
                            break;
                        case NUMERIC:
                            if (DateUtil.isCellDateFormatted(cell)) {
                                rowData.add(cell.getDateCellValue());
                            } else {
                                rowData.add(cell.getNumericCellValue());
                            }
                            break;
                        case BOOLEAN:
                            rowData.add(cell.getBooleanCellValue());
                            break;
                        default:
                            rowData.add("");
                    }
                }
                data.add(rowData.toArray());
            }
            
        } catch (IOException e) {
            logger.error("Error reading Excel file: " + fileName, e);
        }
        
        return data.toArray(new Object[0][]);
    }

    public static Object[][] getDataFromJson(String fileName) {
        List<Object[]> data = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper();
        
        try (InputStream inputStream = TestDataProvider.class.getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {
            
            JsonNode rootNode = mapper.readTree(inputStream);
            
            if (rootNode.isArray()) {
                for (JsonNode node : rootNode) {
                    List<Object> rowData = new ArrayList<>();
                    node.fields().forEachRemaining(entry -> rowData.add(entry.getValue().asText()));
                    data.add(rowData.toArray());
                }
            }
            
        } catch (IOException e) {
            logger.error("Error reading JSON file: " + fileName, e);
        }
        
        return data.toArray(new Object[0][]);
    }

    private static String getResourcePath(String fileName) {
        return TestDataProvider.class.getClassLoader()
                .getResource("testdata/" + fileName).getPath();
    }
}