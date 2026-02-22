package com.mustafa.repository; 

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.mustafa.model.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long>{

	@Query(value = "SELECT * FROM address", nativeQuery = true)
	List<Address> findAllAddresses();
	
	@Query(value = "select * from gallerist.address", nativeQuery = true)
	List<Address> findAllAddressesSql();
	
	@Query(value = "from Address s where s.id = :addressId")
	Optional<Address> findAddressById(Long addressId);
}
