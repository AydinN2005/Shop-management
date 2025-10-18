package Objects;

import LinkedList.*;

public class StoreManager {
    //    this field is our product list
    LinkedList<Product> list = new LinkedList<Product>(Product.class);

    public StoreManager() {
        LoadProducts();
    }

    //    this method prints one product
    public void PrintProduct(Product item) {
        try {
            System.out.println("\n ID : " + item.GetId() + " | Name : " + item.GetName() + " | Price : " + item.GetPrice() + "$ | Quantity : " + item.GetQuantity() + "\n");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //    this method loads the data from db to our linked list
    private void LoadProducts() {
        try {
            Product[] products = DataBaseHandler.LoadProducts();
            if (products != null) {
                for (Product p : products) {
                    list.Push(p);
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //    add product with unique ID
    public void AddProduct(Product p) {
        try {
            if (list.GetHead() != null) {
                if (FindById(p.GetId()) == null) {
                    list.Push(p);
                } else {
                    System.out.println("\n You can not duplicate product (ID is unique) . \n");
                    return;
                }
            } else {
                list.Push(p);
            }
            System.out.println("Product added successfully .");
            SaveChanges();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //    this method prints all products in store
    public void ShowAllProducts() {
        try {
            var current = list.GetHead();
            if (current == null) {
                System.out.println("Nothing found .");
                return;
            }
            while (current != null) {
                PrintProduct(current.GetValue());
                current = current.GetNext();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //    with using index of method we can search specific product in this method
    public Product FindById(int id) {
        try {
            var current = list.GetHead();
            while (current != null) {
                if (current.GetValue().GetId() == id) {
                    return current.GetValue();
                }
                current = current.GetNext();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    //    this method calculate total inventory of products
    public void CalculateTotalValue() {
        try {
            double total_price = 0;
            var current = list.GetHead();
            if (current == null) {
                System.out.println("No product added yet .");
                return;
            }
            while (current != null) {
                total_price += current.GetValue().GetPrice() * current.GetValue().GetQuantity();
                current = current.GetNext();
            }
            System.out.println("Total Inventory Value : " + total_price + "$");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //    this method is for calculate average of prices
    public void CalculateAvg() {
        try {
            double total_price = 0;
            double total_quantity = 0;
            var current = list.GetHead();
            if (current == null) {
                System.out.println("No product added yet .");
                return;
            }
            while (current != null) {
                total_price += current.GetValue().GetPrice() * current.GetValue().GetQuantity();
                total_quantity += current.GetValue().GetQuantity();
                current = current.GetNext();
            }
            System.out.println("Average of inventory : " + (total_price / total_quantity) + "$");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //    this method deletes one of products from store by id
    public void DeleteProduct(int id) {
        try {
            Product found_product = FindById(id);
            if (found_product == null) {
                System.out.println("Product not found .");
            } else {
                list.DeleteItem(found_product);
                System.out.println("Product deleted successfully .");
            }
            SaveChanges();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //    this method will save data on database
    private void SaveChanges() {
        try {
            DataBaseHandler.SaveProducts(list.toArray());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}