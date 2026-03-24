package sg.edu.choppee.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sg.edu.choppee.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

	/*	QUERY
	 * 		SELECT u FROM User u
	 * 			WHERE u.username = :username
	 */
	Optional<User> findByUsername(String username);
	
	/*	QUERY
	 * 		SELECT u FROM User u
	 * 			WHERE u.email = :email
	 */
	Optional<User> findByEmail(String email);
	
	/*	QUERY
	 * 		SELECT u FROM User u
	 * 			WHERE EXISTS
	 * 				(SELECT u FROM User u
	 * 					WHERE u.username = :username) 
	 */
	boolean existsByUsername(String username);
	
	/*	QUERY
	 * 		SELECT u FROM User u
	 * 			WHERE EXISTS
	 * 				(SELECT u FROM User u
	 * 					WHERE u.email = :email)
	 */
	boolean existsByEmail(String email);
	
	
}
