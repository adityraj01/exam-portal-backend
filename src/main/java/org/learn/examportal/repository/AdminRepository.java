package org.learn.examportal.repository;

import org.learn.examportal.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;



@Repository
@CrossOrigin
public interface AdminRepository extends JpaRepository<Admin, Long>{

}
