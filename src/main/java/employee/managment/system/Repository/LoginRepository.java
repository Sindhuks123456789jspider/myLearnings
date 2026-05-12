package employee.managment.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import employee.managment.system.Entity.Users;
@Repository
public interface LoginRepository extends JpaRepository<Users, Long> {
	
	@Query(value = "SELECT * FROM users WHERE name =:name", nativeQuery = true)
    Users findByNameAndPassword(String name);
	

}
