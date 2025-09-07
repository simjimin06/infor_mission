package hello.infor_mission.repository;

import hello.infor_mission.domain.member;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class MemoryMemberRepositoryTest {
    MemoryMemberRepository repository=new MemoryMemberRepository();

    @AfterEach
    public void aftereach(){
        repository.clearStore();

    }

    @Test
    public void save(){
        member member=new member();
        member.setName("spring");

        repository.save(member);

        member result= repository.findById(member.getId()).get();
        assertThat(member).isEqualTo(result);

    }

    @Test
    public void findByName() {
        //given
        member member1 = new member();
        member1.setName("spring1");
        repository.save(member1);

        member member2 = new member();
        member2.setName("spring2");
        repository.save(member2);

        //when
        member result = repository.findByName("spring1").get();
        //then
        Assertions.assertThat(result).isEqualTo(member1);
    }
    @Test
    public void findall(){
        //given
        member member1 = new member();
        member1.setName("spring1");
        repository.save(member1);

        member member2 = new member();
        member2.setName("spring2");
        repository.save(member2);

        //when
        List<member> result=repository.findAll();
        //then
        Assertions.assertThat(result.size()).isEqualTo(2);

    }
}
