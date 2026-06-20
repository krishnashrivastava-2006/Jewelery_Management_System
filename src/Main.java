import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();

        try { FileManager.load(inventory,"products.txt"); }
        catch(Exception e){ System.out.println("No previous data found."); }

        int choice;

        do{
            System.out.println("\n===== Jewelry Management System =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Sort By Name");
            System.out.println("7. Sort By Price");
            System.out.println("8. Total Inventory Value");
            System.out.println("9. Most Expensive Product");
            System.out.println("10. Cheapest Product");
            System.out.println("11. Save Data");
            System.out.println("12. Exit");
            System.out.print("Enter choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch(choice){
                case 1:
                    System.out.print("ID: ");
                    int id=Integer.parseInt(sc.nextLine());
                    System.out.print("Name: ");
                    String name=sc.nextLine();
                    System.out.print("Category: ");
                    String category=sc.nextLine();
                    System.out.print("Price: ");
                    double price=Double.parseDouble(sc.nextLine());
                    inventory.addProduct(new Product(id,name,category,price));
                    break;

                case 2:
                    inventory.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    Product p=inventory.searchProduct(Integer.parseInt(sc.nextLine()));
                    if(p!=null) p.display(); else System.out.println("Not found");
                    break;

                case 4:
                    System.out.print("ID: ");
                    id=Integer.parseInt(sc.nextLine());
                    System.out.print("New Name: ");
                    name=sc.nextLine();
                    System.out.print("New Category: ");
                    category=sc.nextLine();
                    System.out.print("New Price: ");
                    price=Double.parseDouble(sc.nextLine());
                    System.out.println(inventory.updateProduct(id,name,category,price)?"Updated":"Not Found");
                    break;

                case 5:
                    System.out.print("ID: ");
                    System.out.println(inventory.deleteProduct(Integer.parseInt(sc.nextLine()))?"Deleted":"Not Found");
                    break;

                case 6:
                    inventory.sortByName();
                    System.out.println("Sorted by name.");
                    break;

                case 7:
                    inventory.sortByPrice();
                    System.out.println("Sorted by price.");
                    break;

                case 8:
                    System.out.println("Total Value: ₹"+inventory.totalValue());
                    break;

                case 9:
                    Product max=inventory.mostExpensive();
                    if(max!=null) max.display();
                    break;

                case 10:
                    Product min=inventory.cheapest();
                    if(min!=null) min.display();
                    break;

                case 11:
                    try {
                        FileManager.save(inventory,"products.txt");
                        System.out.println("Saved.");
                    }
                    catch(Exception e) {
                        System.out.println("Error saving file");
                    }
                    break;

                case 12:
                    try {
                        FileManager.save(inventory,"products.txt");
                        System.out.println("Thank you!");
                    }
                    catch(Exception e) {
                        System.out.println("Error saving file");
                    }
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        }while(choice!=12);

        sc.close();
    }
}
