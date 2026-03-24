package sg.edu.choppee.repository;

import sg.edu.choppee.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	/*	QUERY
	 * 		SELECT p
	 * 			FROM Product p
	 * 				WHERE p.active = true
	 * 					ORDER BY createdAt DESC
	 */
    List<Product> findByActiveTrueOrderByCreatedAtDesc();

	/*	QUERY
	 * 		SELECT p
	 * 			FROM Product p
	 * 				WHERE p.categoryId = :categoryId
	 * 				AND p.active = true
	 */
    List<Product> findByCategoryIdAndActiveTrue(Long categoryId);

    /*	QUERY
     * 		SELECT p
     * 			FROM Product p
     * 				WHERE p.active = true
     * 					AND (LOWER(p.name) LIKE LOWER(CONCAT('%', :q, '%'))
     * 						OR LOWER(p.brand) LIKE LOWER(CONCAT('%', :q, '%')))
     */
    @Query("SELECT p FROM Product p WHERE p.active = true AND " +
           "(LOWER(p.name) LIKE LOWER(CONCAT('%',:q,'%')) OR " +
           " LOWER(p.brand) LIKE LOWER(CONCAT('%',:q,'%')))")
    List<Product> search(String q);

    /*	QUERY
     * 		SELECT p FROM Product p
     * 			WHERE p.active = true
     * 				ORDER BY p.createdAt DESC
     * 					LIMIT 6
     */
    List<Product> findTop6ByActiveTrueOrderByCreatedAtDesc();

    /*	QUERY
     * 		SELECT p FROM Product p
     * 			WHERE p.active = true
     * 				AND p.discountPercent > 0
     * 					ORDER BY p.discountPercent DESC
     */
    @Query("SELECT p FROM Product p WHERE p.active = true AND p.discountPercent > 0 ORDER BY p.discountPercent DESC")
    List<Product> findDeals();
}
