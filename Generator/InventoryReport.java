public class InventoryReport extends ReportGenerator {

    @Override
    protected void loadData() {
        System.out.println("Carregando dados de estoque do sistema...");
    }

    @Override
    protected void sortData() {
        System.out.println("Ordenando itens de estoque por quantidade crescente...");
    }

    @Override
    protected void formatData() {
        System.out.println("Formatando relatório de estoque com destaque para produtos críticos...");
    }
}
