package com.gmeyer.MyQuestionnaire.repository;

import com.gmeyer.MyQuestionnaire.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
