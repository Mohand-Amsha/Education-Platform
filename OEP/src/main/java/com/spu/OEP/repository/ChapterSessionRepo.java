package com.spu.OEP.repository;

import com.spu.OEP.model.ChapterSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChapterSessionRepo extends JpaRepository<ChapterSession,Long> {
}
