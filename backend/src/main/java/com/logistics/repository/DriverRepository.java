
package com.logistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.entity.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long> {

    boolean existsByDriverCode(String driverCode);

    boolean existsByLicenceNumber(String licenceNumber);

}
