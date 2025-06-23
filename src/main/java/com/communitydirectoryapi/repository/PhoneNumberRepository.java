package com.communitydirectoryapi.repository;

import com.communitydirectoryapi.model.PhoneNumber;
import com.communitydirectoryapi.model.PhoneType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhoneNumberRepository extends JpaRepository<PhoneNumber, Long> {
    List<PhoneNumber> findByPhoneType(PhoneType phoneType);
}
