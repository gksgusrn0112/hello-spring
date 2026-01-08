package hello.hello_spring.repository;

import hello.hello_spring.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataJpaMemberRepository extends JpaRepository<Member,Long>, MemberRepository {
    //첫번째는 T, T는 멤버, 두번째는 ID의 타입(식별자 PK)의 타입

    @Override
    Optional<Member> findByName(String name);
    //스프링 데이터 JPA가 JPA 리파지토리를 받고 있으면 구현체를 자동으로 만들어줌
    //따라서 스프링에 자동으로 등록해줌

}
