package com.modusoftware.test.repository;

import com.modusoftware.test.entity.Employee;
import com.modusoftware.test.entity.Title;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TitleRepository extends CrudRepository<Title, Long> {

    public Title findTitleByTitleName(String titleName);

}
