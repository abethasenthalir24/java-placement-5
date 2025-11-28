// Step 1: Define the interface
interface ExportSystem {
    void exportData(String data);
}

// Step 2: Implement the interface for CSV export
class CSVExport implements ExportSystem {
    @Override
    public void exportData(String data) {
        System.out.println("Exporting data to CSV format: " + data);
    }
}


class JSONExport implements ExportSystem {
    @Override
    public void exportData(String data) {
        System.out.println("Exporting data to JSON format: " + data);
    }
}

// Step 4: Implement the interface for XML export
class XMLExport implements ExportSystem {
    @Override
    public void exportData(String data) {
        System.out.println("Exporting data to XML format: " + data);
    }
}

// Step 5: Main class to test the exports
public class ExportSystemDemo {
    public static void main(String[] args) {
        String data = "Name, Age, Country\nJohn, 30, USA\nAlice, 25, UK";

        ExportSystem csvExport = new CSVExport();
        ExportSystem jsonExport = new JSONExport();
        ExportSystem xmlExport = new XMLExport();

        csvExport.exportData(data);
        jsonExport.exportData(data);
        xmlExport.exportData(data);
    }
}
