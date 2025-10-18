package Objects;

import LinkedList.LinkedList;
import LinkedList.Node;

public class Product {
    //    our object`s fields
    private int Id;
    private String Name;
    private int Price;
    private int Quantity;

    //    getters and setters
    //    Id field getter and setter
    public void SetId(int id) {
        this.Id = id;
    }

    public int GetId() {
        return this.Id;
    }

    //    name field getter and setter
    public void SetName(String name) {
        this.Name = name;
    }

    public String GetName() {
        return this.Name;
    }

    //    price field getter and setter
    public void SetPrice(int price) {
        this.Price = price;
    }

    public int GetPrice() {
        return this.Price;
    }

    //    quantity getter and setter
    public void SetQuantity(int quantity) {
        this.Quantity = quantity;
    }

    public int GetQuantity() {
        return this.Quantity;
    }

    //    this method customizes toString method for making true format
    @Override
    public String toString() {
        return GetId() + "," + GetName() + "," + GetPrice() + "," + GetQuantity();
    }
}