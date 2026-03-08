package ap1._2.brenda.delao.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "product")
public class Product {

    @Id
    private String id;
    private String name;
    private String brand;
    private String amount;
    private String color;
    private String category;
    private String price;
    private String state;
}