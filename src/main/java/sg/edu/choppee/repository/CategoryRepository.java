package sg.edu.choppee.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sg.edu.choppee.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

	/*	QUERY
	 * 		SELECT c
	 * 			FROM Category c
	 * 				WHERE c.name = :name
	 */
	Optional<Category> findByName(String name);
	
}
