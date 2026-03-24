package sg.edu.choppee.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

/**
 * A completed purchase (snapshot of the cart at checkout time).
 * Named PurchaseOrder to avoid clashing with the SQL reserved word ORDER.
 * Table mapped to "purchase_orders".
 *
 * Associations:
 *   @ManyToOne  → User       (many orders placed by one user)
 *   @OneToMany  → OrderItem  (one order contains many line-items)
 *
 * Data types:
 *   Long          – id
 *   Double        – totalAmount
 *   String        – shippingAddress, notes
 *   OrderStatus   – status  (stored as STRING via @Enumerated)
 *   LocalDateTime – orderDate, deliveredAt
 */
@Entity
@Table(name = "purchase_orders")
public class PurchaseOrder {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** Double – grand total including all items at checkout prices */
	@Column(name = "total_amount", nullable = false)
	private Double totalAmount;

	/** String – full delivery address captured at checkout */
	@Column(name = "shipping_address", length = 500)
	private String shippingAddress;

	@Column(length = 300)
	private String notes;

	/** Enum stored as VARCHAR; never as ordinal to survive reordering. */
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private OrderStatus status;

	/** LocalDateTime – when the order was placed */
	@Column(nullable = false)
	private LocalDateTime orderDate;

	/** LocalDateTime – when the order was delivered (nullable until delivered) */
	private LocalDateTime deliveredAt;

	//  Associations
	
	/** @ManyToOne – many orders belong to one user; FK user_id. */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	/** @OneToMany – one order has many line-items. */
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<OrderItem> items = new ArrayList<>();
	
    //  Lifecycle 

    @PrePersist
    protected void onCreate() {
//        this.orderDate = LocalDateTime.now(); // handled by mysql
        if (this.status == null) this.status = OrderStatus.PENDING;
    }
    
    // business helpers
    
	public int getTotalQuantity() {
		return items.stream().mapToInt(OrderItem::getQuantity).sum();
	}
	
	// constructors
	
	public PurchaseOrder() {}
	public PurchaseOrder(Double totalAmount, String shippingAddress, String notes, OrderStatus status,
			LocalDateTime orderDate, LocalDateTime deliveredAt) {
		this.totalAmount = totalAmount;
		this.shippingAddress = shippingAddress;
		this.notes = notes;
		this.status = status;
		this.orderDate = orderDate;
		this.deliveredAt = deliveredAt;
	}
	
	// getters setters
	
	public Long getId() { return id; }
	public Double getTotalAmount() { return totalAmount; }
	public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
	public String getShippingAddress() { return shippingAddress; }
	public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
	public String getNotes() { return notes; }
	public void setNotes(String notes) { this.notes = notes; }
	public OrderStatus getStatus() { return status; }
	public void setStatus(OrderStatus status) { this.status = status; }
	public LocalDateTime getOrderDate() { return orderDate; }
	public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
	public LocalDateTime getDeliveredAt() { return deliveredAt; }
	public void setDeliveredAt(LocalDateTime deliveredAt) { this.deliveredAt = deliveredAt; }
	public User getUser() { return user; }
	public void setUser(User user) { this.user = user; }
	public List<OrderItem> getItems() { return items; }
	public void setItems(List<OrderItem> items) { this.items = items; }	
	
	// extra helpers
	
	@Override
	public String toString() {
		return "PurchaseOrder [id=" + id + ", totalAmount=" + totalAmount + ", shippingAddress=" + shippingAddress
				+ ", notes=" + notes + ", status=" + status + ", orderDate=" + orderDate + ", deliveredAt="
				+ deliveredAt + "]";
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PurchaseOrder other = (PurchaseOrder) obj;
		return Objects.equals(id, other.id);
	}
	
}
