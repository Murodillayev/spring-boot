package uz.pdp.warehouse.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Product extends IdEntity {
    private String name;
    private String description;
    private String quantity;
    private Warehouse warehouse;
}
