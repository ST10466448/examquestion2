public class ProductSales implements iProductSales{
    private int[][] salesData;
    private int salesLimit;

    public ProductSales(int[][] salesData, int SALES_LIMIT){
        this.salesData= this.salesData;
        this.salesLimit=salesLimit;
    }
    @Override
    public int[][] GetProductSales() {
        return salesData;
    }
    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int[] row : salesData) {
            for (int sale : row) {
                total += sale;
            }
        }
        return total;
    }
    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        for (int[] row : salesData) {
            for (int sale : row) {
                if (sale > salesLimit) count++;
            }
        }
        return count;
    }
    @Override
    public int GetSalesUnderLimit() {
        int count = 0;
        for (int[] row : salesData) {
            for (int sale : row) {
                if (sale < salesLimit) count++;
            }
        }
        return count;
    }
    @Override
    public int GetProductProcessed() {
        return salesData.length;
    }
    @Override
    public int GetAverageSales() {
        int total = GetTotalSales();
        int count = 0;
        for (int[] row : salesData) {
            count += row.length;
        }
        return count == 0 ? 0 : total / count;
    }
}
