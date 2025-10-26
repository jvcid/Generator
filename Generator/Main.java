public class Main {
    public static void main(String[] args) {
        ReportGenerator sales = new SalesReport();
        ReportGenerator inventory = new InventoryReport();
        ReportGenerator customers = new CustomerReport();

        System.out.println("=== GERANDO RELATÓRIO DE VENDAS ===");
        sales.generateReport();

        System.out.println("=== GERANDO RELATÓRIO DE ESTOQUE ===");
        inventory.generateReport();

        System.out.println("=== GERANDO RELATÓRIO DE CLIENTES ===");
        customers.generateReport();
    }
}
