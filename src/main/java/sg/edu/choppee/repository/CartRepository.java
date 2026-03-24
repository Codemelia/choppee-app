package sg.edu.choppee.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sg.edu.choppee.model.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

	/* QUERY
	 * 	SELECT c
	 * 		FROM Cart c
	 * 			WHERE c.userId = :userId
	 */
	Optional<Cart> findByUserId(Long userId);
	
}
