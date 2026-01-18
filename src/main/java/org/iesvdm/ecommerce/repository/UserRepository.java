package org.iesvdm.ecommerce.repository;

import org.iesvdm.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
