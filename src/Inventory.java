import java.util.*;

public class Inventory {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product p){ products.add(p); }

    public ArrayList<Product> getProducts(){ return products; }

    public void viewProducts(){
        if(products.isEmpty()){
            System.out.println("No products available.");
            return;
        }
        for(Product p: products) p.display();
    }

    public Product searchProduct(int id){
        for(Product p: products){
            if(p.getId()==id) return p;
        }
        return null;
    }

    public boolean deleteProduct(int id){
        Product p = searchProduct(id);
        if(p!=null){
            products.remove(p);
            return true;
        }
        return false;
    }

    public boolean updateProduct(int id,String name,String category,double price){
        Product p = searchProduct(id);
        if(p==null) return false;
        p.setName(name);
        p.setCategory(category);
        p.setPrice(price);
        return true;
    }

    public void sortByPrice(){
        products.sort(Comparator.comparingDouble(Product::getPrice));
    }

    public void sortByName(){
        products.sort(Comparator.comparing(Product::getName));
    }

    public double totalValue(){
        double sum=0;
        for(Product p: products) sum += p.getPrice();
        return sum;
    }

    public Product mostExpensive(){
        return products.stream().max(Comparator.comparingDouble(Product::getPrice)).orElse(null);
    }

    public Product cheapest(){
        return products.stream().min(Comparator.comparingDouble(Product::getPrice)).orElse(null);
    }
}
