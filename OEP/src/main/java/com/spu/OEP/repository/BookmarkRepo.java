package com.spu.OEP.repository;

import com.spu.OEP.model.BookmarkCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookmarkRepo extends JpaRepository<BookmarkCourse,Long> {
   Optional<BookmarkCourse> findByUserUserId(long userId);
}
