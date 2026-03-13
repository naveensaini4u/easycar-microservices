package com.naveen.easycar_auth.repository;


import com.naveen.easycar_auth.entity.AppRole;
import com.naveen.easycar_auth.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository
        extends JpaRepository<AppRole, Long> {

    Optional<AppRole> findByName(RoleName name);
}
