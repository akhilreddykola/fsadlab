package com.klef.fsadexam;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface PaymentRepository extends JpaRepository<Payment,Integer>
{
    @Modifying
    @Query("delete from Payment p where p.id = :pid")
    void deleteByPaymentId(@Param("pid") int id);
}