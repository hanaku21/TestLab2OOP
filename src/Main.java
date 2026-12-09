// Task 6
public class Main {
    public static void main(String[] args) {
        // TODO Task 6:
        //  1. Create 3 products:
        //       new Product("P001", "Notebook", 59.5, 20, "Stationery")
        //       new Product("P002", "Pen", 15.0)
        //       new Product("P003", "Bag", 250.0, 3, "Bags")
        //  2. Print these 6 lines. Use the CLASS NAME for static members,
        //     for example Product.getTotalProducts() and PriceUtil.toBaht(...)
        //       Products created: 3
        //       P003 id: 3
        //       Pen with VAT: 16.05 THB
        //       Bag low stock: true
        //       Bag 20% off: 200.00 THB
        //       Cheaper: Pen
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product p2 = new Product("P002", "Pen", 15.0);
        Product p3 = new Product("P003", "Bag", 250.0, 3, "Bags");
        System.out.println("Products created: " + Product.getTotalProducts());
        System.out.println(p3.code + " id: " + p3.id);
        System.out.println(p2.name + " with VAT: " + PriceUtil.toBaht(PriceUtil.withVat(p2.price)));
        System.out.println(p3.name + " low stock: " + p3.isLowStock());
        System.out.println(p3.name + " 20% off: " + PriceUtil.toBaht(PriceUtil.applyDiscount(p3.price, 20)));
        Product cheaperProduct = Product.cheaper(p2, p3);
        System.out.println("Cheaper: " + cheaperProduct.name);
        
    }
}
