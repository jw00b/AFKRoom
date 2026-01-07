package ir.JWOOB.afkroom.shop;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ShopCategory {
    private String id;
    private String name;
    private int slot;
    private String icon;
    private List<String> lore;
    private boolean enabled;
}