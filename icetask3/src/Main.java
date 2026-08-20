
    void main() {
        SalesModel model = new SalesModel();
        model.shoeBrand = "NIKE";
        model.brandSales = 100;

        PrintSales printSales = new PrintSales(model);
        printSales.Print();
    }
