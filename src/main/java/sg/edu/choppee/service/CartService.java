package sg.edu.choppee.service;

import sg.edu.choppee.exception.NotFoundException;
import sg.edu.choppee.exception.OutOfStockException;
import sg.edu.choppee.model.*;
import sg.edu.choppee.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * CartService – manages all shopping-cart operations.
 *
 * Responsibilities:
 *   - Fetch the cart that belongs to the currently logged-in user.
 *   - Add a new product (or increment its quantity if already present).
 *   - Update the quantity of an existing line-item.
 *   - Remove a single line-item.
 *   - Empty the entire cart (called by OrderService after checkout).
 *
 * ╔═══════════════════════════════════════════════════════════════╗
 * ║  @Transactional attribute quick-reference                    ║
 * ╠═══════════════════════════════════════════════════════════════╣
 * ║  propagation  – what to do when a transaction already exists  ║
 * ║                 when this method is called:                   ║
 * ║    REQUIRED      join existing, or start a new one (default)  ║
 * ║    REQUIRES_NEW  always start fresh; suspend the outer tx     ║
 * ║    SUPPORTS      use existing if present; no tx otherwise     ║
 * ║    NOT_SUPPORTED always run outside any transaction           ║
 * ║    MANDATORY     must already be inside a transaction         ║
 * ║    NEVER         must NOT be inside a transaction             ║
 * ║    NESTED        savepoint inside the current transaction     ║
 * ╠═══════════════════════════════════════════════════════════════╣
 * ║  isolation    – what uncommitted changes from OTHER sessions   ║
 * ║                 are visible to this transaction:              ║
 * ║    DEFAULT          database default (usually READ_COMMITTED)  ║
 * ║    READ_UNCOMMITTED can see uncommitted rows (dirty reads OK)  ║
 * ║    READ_COMMITTED   only sees committed rows (no dirty reads)  ║
 * ║    REPEATABLE_READ  same SELECT returns same rows within tx    ║
 * ║    SERIALIZABLE     strictest; fully serialised execution      ║
 * ╠═══════════════════════════════════════════════════════════════╣
 * ║  readOnly     – hint to JPA: skip dirty-checking flush.       ║
 * ║                 Set true for pure SELECT methods.             ║
 * ║  rollbackFor  – exception types that trigger rollback.        ║
 * ║                 Default: RuntimeException + Error.            ║
 * ║  timeout      – max seconds before forced rollback (-1=none)  ║
 * ╚═══════════════════════════════════════════════════════════════╝
 */
@Service
public class CartService {

	@Autowired
	private CartRepository cRepo;
	
	@Autowired
	private CartItemRepository ciRepo;
	
	@Autowired
	private ProductRepository pRepo;
	
	// READ OPERATIONS
	
	// returns Cart that belongs to user
	@Transactional
	public Cart getCartForUser(Long userId) {
		return cRepo.findByUserId(userId)
				.orElseThrow(() -> 
					new NotFoundException(
						Cart.class.getSimpleName(),
						User.class.getSimpleName(),
						userId));
	}
	
	// count items in cart belonging to user
	@Transactional
	public int countItems(Long userId) {
		return cRepo.findByUserId(userId)
			.map(c -> ciRepo.countByCartId(c.getId())) // applies count by cartId to each cart item
			.orElse(0); // return 0 if no cart found
	}
	
	// helper to load product from db
	private Product loadProduct(Long productId) {
		return pRepo.findById(productId)
			.orElseThrow(() -> 
				new NotFoundException(
					Product.class.getSimpleName(),
					Product.class.getSimpleName(),
					productId));
	}
	
	// WRITE OPERATIONS
	
	// adds specified product to user's cart
	// if product is already in cart, quantity is incremented
	
	public void addToCart(Long userId, Long productId, Integer quantity) {
		
		// default to 1 if caller passes null/zero/neg quantity
		Integer finalQuantity = (quantity == null || quantity < 1) ? 1 : quantity;
		
		// load user's cart
		Cart cart = getCartForUser(userId);
		
		// load product from db
		Product product = loadProduct(productId);
			
		// reject request if product no stock
		if (!product.isInStock()) {
			throw new OutOfStockException(
				Product.class.getSimpleName(),
				product.getName()
			);
		}
		
		// check whether product already has line item in cart
		CartItem newItem = ciRepo.findByCartIdAndProductId(cart.getId(), productId)
			.map(existItem -> { // handles present optional
				existItem.setQuantity( // update quantity with new quantity
					existItem.getQuantity() + finalQuantity
				);
				return existItem; // return it to map to newItem
			}).orElse(new CartItem(cart, product, finalQuantity)); // handles empty optional
		
		// insert into cart_items
		ciRepo.save(newItem);
		
	}
	
}
