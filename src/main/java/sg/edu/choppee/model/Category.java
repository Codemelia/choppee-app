package sg.edu.choppee.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * Product category (e.g. "Chef Knives", "Axes & Hatchets").
 *
 * Associations:
 *   @OneToMany → Product  (a category groups many products)
 */
@Entity
@Table(name = "categories")
public class Category {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true, length = 80)
	private String name;
	
	@Column(length = 255)
	private String description;
	
	// deleting category should not delete products, so no cascade
	@OneToMany(mappedBy = "category", fetch = FetchType.LAZY)
	private List<Product> products = new ArrayList<>();
	
	// constructors
	
	public Category() {}
	public Category(String name, String description) {
		this.name = name;
		this.description = description;
	}
	
	// getters setters
	
	public Long getId() { return id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public List<Product> getProducts() { return products; }
	public void setProducts(List<Product> products) { this.products = products; }
	
	// extra helpers
	
	@Override
	public String toString() {
		return "Category [id=" + id + ", name=" + name + "]";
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
		Category other = (Category) obj;
		return Objects.equals(id, other.id);
	}

}
