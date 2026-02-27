package com.accoliteLibrary.lib.repo;
import com.accoliteLibrary.lib.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepo extends JpaRepository<Member, Integer> {}
