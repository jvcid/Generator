public class SalesReport extends ReportGenerator {

    @Override
    protected void loadData() {
        System.out.println("Carregando dados de vendas do banco de dados...");
    }

    @Override
    protected void sortData() {
        System.out.println("Ordenando dados de vendas por valor decrescente...");
    }

    @Override
    protected void formatData() {
        System.out.println("Formatando relatório de vendas com totais e gráficos...");
    }

    @Override
    protected void printReport() {
        System.out.println("Relatório de Vendas pronto para exportar em PDF.\n");
    }
}
