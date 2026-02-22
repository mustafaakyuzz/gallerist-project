package com.mustafa.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.mustafa.model.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long>{
	@Query(value = "select * from account", nativeQuery = true)
	List<Account> findAllAccounts();
	
	@Query(value = "select * from gallerist.account", nativeQuery = true)
	List<Account> findAllAccountsSql();
	
	@Query(value = "from Account s where s.id = :accountId")
	Optional<Account> findAccountById(Long accountId);
}
