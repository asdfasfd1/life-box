package com.lifebox.repository;

import com.lifebox.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    List<Contact> findAllByOrderByNameAsc();
    @Query(value = "SELECT * FROM contacts c WHERE c.last_contact_date IS NOT NULL " +
           "AND TIMESTAMPDIFF(MONTH, c.last_contact_date, CURDATE()) >= :months", nativeQuery = true)
    List<Contact> findContactsByUncontactedMonths(@Param("months") int months);
}
