package com.etc.repository;

import com.etc.entity.Account;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNo(String accountNo);

    // 使用原生 SQL 查询
    @Query(value = "SELECT * FROM account WHERE user_id = :userId", nativeQuery = true)
    Optional<Account> findByUserId(@Param("userId") Long userId);

    // 或者使用 JPQL
    // @Query("SELECT a FROM Account a WHERE a.userId = :userId")
    // Optional<Account> findByUserId(@Param("userId") Long userId);
}
