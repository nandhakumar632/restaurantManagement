package restaurant.model;

import java.util.ArrayList;

public class Order {
	
	private int orderId;
    private int customerId;
    private int restaurantId;
    private ArrayList<Integer> menuItemIds = new ArrayList<>();
    private double totalAmount;
    private String orderStatus;
    private String orderDateTime;
    private String cancelDateTime;
    
    
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public int getRestaurantId() {
		return restaurantId;
	}
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}
	public ArrayList<Integer> getMenuItemIds() {
		return menuItemIds;
	}
	public void setMenuItemIds(ArrayList<Integer> menuItemIds) {
		this.menuItemIds = menuItemIds;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public String getOrderDateTime() {
		return orderDateTime;
	}
	public void setOrderDateTime(String orderDateTime) {
		this.orderDateTime = orderDateTime;
	}
	public String getCancelDateTime() {
		return cancelDateTime;
	}
	public void setCancelDateTime(String cancelDateTime) {
		this.cancelDateTime = cancelDateTime;
	}

    
	public void addMenuItem(int menuItemId) {
		menuItemIds.add(menuItemId);
	}
	
	
	
  

   
    
	

}
