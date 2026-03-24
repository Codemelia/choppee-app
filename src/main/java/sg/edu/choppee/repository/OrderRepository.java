package sg.edu.choppee.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sg.edu.choppee.model.PurchaseOrder;

@Repository
public interface OrderRepository extends JpaRepository<PurchaseOrder, Long> {

	/*	QUERY
	 * 		SELECT o
	 * 			FROM PurchaseOrder o
	 * 				WHERE o.userId = :userId
	 * 					ORDER BY o.orderDate DESC
	 */
	Optional<PurchaseOrder> findByUserIdOrderByOrderDateDesc(Long userId);
	
}