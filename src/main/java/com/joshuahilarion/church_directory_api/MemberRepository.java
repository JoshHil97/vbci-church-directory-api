package com.joshuahilarion.church_directory_api;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    // Find members by ministry
    List<Member> findByMinistryIgnoreCase(String ministry);

    // Search members by part of their name
    List<Member> findByFullNameContainingIgnoreCase(String namePart);
}
