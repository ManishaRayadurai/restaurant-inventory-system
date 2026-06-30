package com.wipro.ris.service;
import com.wipro.ris.entity.Ingredient;
import com.wipro.ris.entity.DishUsage;
import com.wipro.ris.entity.RefillRecord;
import com.wipro.ris.util.*;
import java.util.ArrayList;
public class InventoryService {
	private ArrayList<Ingredient> ingredients;
	private ArrayList<DishUsage> usageLogs;
	 private ArrayList<RefillRecord> refillLogs;
	public InventoryService(ArrayList<Ingredient> ingredients,ArrayList<DishUsage>usageLogs,ArrayList<RefillRecord>refillLogs) {
		this.ingredients=ingredients;
		this.usageLogs=usageLogs;
		this.refillLogs=refillLogs;
	}
	public Ingredient findIngredient(String ingredientId) 
			throws IngredientNotFoundException{
		for(Ingredient i:ingredients) {
			if(i.getIngredientId().equals(ingredientId)) {
				return i;
			}
		}
		throw new IngredientNotFoundException("Ingredient not found");
	}
	public void addIngredient(Ingredient i) {
		ingredients.add(i); 
	}

    public void recordUsage(String usageId, String ingredientId,double qty, String date, String dishName)
    		throws IngredientNotFoundException,InvalidStockOperationException {
        Ingredient ing = findIngredient(ingredientId);
        if (qty > ing.getAvailableQty()) {
            throw new InvalidStockOperationException("Not enough stock");
        }

        ing.setAvailableQty(ing.getAvailableQty() - qty);

        usageLogs.add(new DishUsage(
                usageId, ingredientId, qty, date, dishName));
    }
    
    public void refillStock(String refillId, String ingredientId,
            double qtyAdded, String supplierName,
            String date)
throws IngredientNotFoundException,
   RefillRecordException {

Ingredient ing = findIngredient(ingredientId);

if (qtyAdded <= 0) {
throw new RefillRecordException("Invalid refill quantity");
}

ing.setAvailableQty(ing.getAvailableQty() + qtyAdded);

refillLogs.add(new RefillRecord());

}
    public ArrayList<Ingredient> getLowStockIngredients() {
        ArrayList<Ingredient> lowStock = new ArrayList<>();
        for (Ingredient i : ingredients) {
            if (i.getAvailableQty() < i.getMinRequiredQty()) {
                lowStock.add(i);
            }
        }
        return lowStock;
    }	
    public String generateInventorySummary() {
        String result = "";

        for (Ingredient i : ingredients) {
            result += i.getName() + " : "
                    + i.getAvailableQty() + " "
                    + i.getUnit() + "\n";
        }

        return result;
    }

}
