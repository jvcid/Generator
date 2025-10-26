public class CustomerReport extends ReportGenerator {

    @Override
    protected void loadData() {
        System.out.println("Carregando dados de clientes do CRM...");
    }

    @Override
    protected void sortData() {
        System.out.println("Ordenando clientes por nome em ordem alfabética...");
    }

    @Override
    protected void formatData() {
        System.out.println("Formatando relatório de clientes com dados de contato e histórico...");
    }

    @Override
    protected void printReport() {
        System.out.println("Relatório de Clientes gerado e enviado por e-mail.\n");
    }
}
