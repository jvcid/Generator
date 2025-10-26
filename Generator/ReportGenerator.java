public abstract class ReportGenerator {
    public final void generateReport() {
        loadData();
        sortData();
        formatData();
        printReport();
    }

    protected abstract void loadData();
    protected abstract void sortData();
    protected abstract void formatData();

    protected void printReport() {
        System.out.println("Relatório gerado com sucesso!\n");
    }
}
