package sg.edu.choppee.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
        
/**
 * Descriptive label for products (e.g. "Handcrafted", "Premium", "Carbon Steel").
 *
 * Associations:
 *   @ManyToMany ← Product  (many products can share many tags)
 *                            Product owns the join table product_tags.
 */
@Entity
@Table(name = "tags")
public class Tag {

	 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;
    
    // associations

    /** @ManyToMany – inverse (mappedBy); Product is the owner side. */
    @ManyToMany(mappedBy = "tags", fetch = FetchType.LAZY)
    private Set<Product> products = new HashSet<>();
    
	// constructors
	
	public Tag() {}
	public Tag(String name) {
		this.name = name;
	}
    
    // getters setters
	
	public Long getId() { return id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	// extra helpers
	
	@Override
	public String toString() {
		return "Tag [id=" + id + ", name=" + name + "]";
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
		Tag other = (Tag) obj;
		return Objects.equals(id, other.id);
	}

}
