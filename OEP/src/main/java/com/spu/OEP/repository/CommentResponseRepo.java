package com.spu.OEP.repository;

import com.spu.OEP.DTO.CommentResponseDTO;
import com.spu.OEP.model.CommentResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface CommentResponseRepo extends JpaRepository<CommentResponse,Long> {

@Query("SELECT new com.spu.OEP.DTO.CommentResponseDTO(cr.message, cr.responseDate, a.email, uim.imageUrl) " +
        "FROM CommentResponse cr " +
        "INNER JOIN cr.comment c " +
        "INNER JOIN c.user u " +
        "INNER JOIN u.account a " +
        "INNER JOIN u.userImg uim " +
        "WHERE c.commentId = :commentId")
    Collection<CommentResponseDTO> findAllByCommentCommentId(@Param("commentId") long commentId);
}
