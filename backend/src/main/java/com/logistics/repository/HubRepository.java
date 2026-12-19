
package com.logistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.entity.Hub;

public interface HubRepository extends JpaRepository<Hub, Long> {

    boolean existsByHubCode(String hubCode);

}
