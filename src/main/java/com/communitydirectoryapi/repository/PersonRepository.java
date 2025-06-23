package com.communitydirectoryapi.repository;

import com.communitydirectoryapi.model.Person;
import com.communitydirectoryapi.projection.PersonView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    Page<PersonView> findAllBy(Pageable pageable);
}
