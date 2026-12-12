package com.backend.jobportal.repository;

import com.backend.jobportal.entity.Company;
import com.backend.jobportal.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact,Long> {
}
