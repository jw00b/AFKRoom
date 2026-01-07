package ir.JWOOB.afkroom.shop;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ShopItem {
    private String id;
    private String category;
    private int slot;
    private String material;
    private String name;
    private List<String> lore;
    private int price;
    private String type;
    private String give;
    private int amount;
    private String permission;
    private int durationHours;
    private List<String> commands;
    private String boosterType;
    private int stock;
    private int cooldownSeconds;
    private int requiredRank;
    private boolean enabled;
}