import java.io.*;

public class FileManager {

    public static void save(Inventory inventory,String file) throws IOException{
        PrintWriter pw = new PrintWriter(new FileWriter(file));
        for(Product p : inventory.getProducts()){
            pw.println(p.toString());
        }
        pw.close();
    }

    public static void load(Inventory inventory,String file) throws IOException{
        File f = new File(file);
        if(!f.exists()) return;

        BufferedReader br = new BufferedReader(new FileReader(f));
        String line;

        while((line=br.readLine())!=null){
            String[] data = line.split(",");
            inventory.addProduct(
                new Product(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    Double.parseDouble(data[3])
                )
            );
        }
        br.close();
    }
}
