package test.customer.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import test.customer.model.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsersRepository extends JpaRepository<Users,Long> {
    @Query(
            value = "select u.* from users u " +
                    "where (:email = '' or u.email = :email) " +
                    "and (u.active = :isActive)",
            nativeQuery = true
    )
    List<Users> queryFindUsersByEmailAndIsActive(@Param("email") String email, @Param("isActive") Boolean isActive);
}
