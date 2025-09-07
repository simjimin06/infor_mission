package hello.infor_mission.repository;

import hello.infor_mission.domain.member;

import java.util.List;
import java.util.Optional;


public interface MemberRepository {
    member save(member member);
    Optional<member> findById(Long id);
    Optional<member> findByName(String name);
    List<member> findAll();
}
