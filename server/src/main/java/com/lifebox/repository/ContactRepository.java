package com.lifebox.repository;

import com.lifebox.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    List<Contact> findAllByOrderByNameAsc();
    @Query("SELECT c FROM Contact c WHERE c.lastContactDate IS NOT NULL " +
           "AND TIMESTAMPDIFF(MONTH, c.lastContactDate, CURRENT_DATE) >= :months")
    List<Contact> findContactsByUncontactedMonths(int months);
}
