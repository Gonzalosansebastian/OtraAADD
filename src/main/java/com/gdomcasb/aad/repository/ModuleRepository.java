package com.gdomcasb.aad.repository;


import com.gdomcasb.aad.model.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {

    public List<Module> findByCode(String code);


}
