package sg.edu.choppee.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sg.edu.choppee.model.Tag;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long>{

	/*	QUERY
	 * 		SELECT t FROM Tag t
	 * 			WHERE t.name = :name
	 */
	Optional<Tag> findByName(String name);
	
}
