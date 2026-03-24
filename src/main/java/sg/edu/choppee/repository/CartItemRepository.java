package sg.edu.choppee.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sg.edu.choppee.model.CartItem;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

	/* QUERY
	 * 	SELECT c
	 * 		FROM CartItem c
	 * 		WHERE c.cartId = :cartId
	 * 			AND c.productId = :productId
	 */
	Optional<CartItem> findByCartIdAndProductId(Long cartId, Long productId);
	
	/* QUERY
	 * 	COUNT c
	 * 		FROM CartItem c
	 * 		WHERE c.cartId = :cartId
	 */
	int countByCartId(Long cartId);
	
}
