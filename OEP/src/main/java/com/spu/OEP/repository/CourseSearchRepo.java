package com.spu.OEP.repository;

import com.spu.OEP.DTO.SearchDTO;
import com.spu.OEP.model.Course;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseSearchRepo {
    @Autowired
    private EntityManager em;
    public List<Course> findAllByCriteria(SearchDTO searchDTO){
        CriteriaBuilder criteriaBuilder= em.getCriteriaBuilder();
        CriteriaQuery<Course>criteriaQuery=criteriaBuilder.createQuery(Course.class);
        List<Predicate> predicates=new ArrayList<>();
        Root<Course> root=criteriaQuery.from(Course.class);
        if (searchDTO.getTitle()!=null){
            Predicate titlePredicate=criteriaBuilder
                    .like(root.get("title"),"%"+searchDTO.getTitle()+"%");
            predicates.add(titlePredicate);
        }
        if (searchDTO.getCategory()!=null){
            Predicate categoryPredicate=criteriaBuilder
                    .like(root.get("category"),"%"+searchDTO.getCategory()+"%");
            predicates.add(categoryPredicate);//fix;
        }
        if (searchDTO.getLevel()!=null){
            Predicate levelPredicate=criteriaBuilder
                    .like(root.get("level"),"%"+searchDTO.getLevel()+"%");
            predicates.add(levelPredicate);
        }
        criteriaQuery.where(criteriaBuilder.or(predicates.toArray(new Predicate[0])));
        TypedQuery<Course> query=em.createQuery(criteriaQuery);
        return query.getResultList();
    }
}
