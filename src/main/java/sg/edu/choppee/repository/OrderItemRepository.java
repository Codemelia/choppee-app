package sg.edu.choppee.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sg.edu.choppee.model.OrderItem;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

	/*	QUERY
	 * 		SELECT oi
	 * 			FROM OrderItem oi
	 * 				WHERE oi.orderId = :orderId
	 */
	Optional<OrderItem> findByOrderId(Long orderId);
	
}