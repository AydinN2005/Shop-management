import Objects.*;
import LinkedList.LinkedList;

void main() {
    StoreManager manager = new StoreManager();
    try {
        while (true) {
            String menu = "===== Store Product Management ===== \n 1.Add product \n 2.Show all products \n 3.Find product by ID \n 4.Show total inventory value \n 5.Show average of inventory* \n 6.Delete product by ID \n 7.Exit \n Enter option : ";
            System.out.print(menu);
            Scanner input = new Scanner(System.in);
            int user_input = input.nextInt();
            switch (user_input) {
                case 1: {
                    Product product = new Product();
                    System.out.print("Enter ID : ");
                    product.SetId(input.nextInt());
                    input.nextLine();
                    System.out.print("Enter Name : ");
                    product.SetName(input.nextLine());
                    System.out.print("Enter Price : ");
                    product.SetPrice(input.nextInt());
                    input.nextLine();
                    System.out.print("Enter Quantity : ");
                    product.SetQuantity(input.nextInt());
                    input.nextLine();
                    manager.AddProduct(product);
                    break;
                }
                case 2: {
                    manager.ShowAllProducts();
                    break;
                }
                case 3: {
                    System.out.print("Enter product ID : ");
                    Product FoundProduct = manager.FindById(input.nextInt());
                    if (FoundProduct == null) {
                        System.out.println("Product not found .");
                    } else {
                        manager.PrintProduct(FoundProduct);
                    }
                    break;
                }
                case 4: {
                    manager.CalculateTotalValue();
                    break;
                }
                case 5: {
                    manager.CalculateAvg();
                    break;
                }
                case 6: {
                    System.out.print("Enter product ID : ");
                    manager.DeleteProduct(input.nextInt());
                    break;
                }
                case 7: {
                    break;
                }
                default:
                    System.out.println("Enter a correct number .");
                    break;
            }
            if (user_input == 7) {
                break;
            }
        }
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
