package hello.hello_spring.repository;

import hello.hello_spring.domain.Member;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class JpaMemberRepository implements MemberRepository {

    //JPA를 쓰려면 EntityManager로 주입 받아야 함
    private final EntityManager em;

    public JpaMemberRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public Member save(Member member) {
        em.persist(member); //persist: 영구 저장하다.
        return member;
    }
    //이렇게 하면 JPA가 알아서 insert문을 만들어서 DB에 저장해줌

    @Override
    public Optional<Member> findById(Long id) {
        Member member = em.find(Member.class, id);
        return Optional.ofNullable(member);
    }

    @Override
    public Optional<Member> findByName(String name) {
        List<Member> result = em.createQuery("select m from Member m where m.name = :name", Member.class)
                .setParameter("name", name)
                .getResultList();
        return result.stream().findAny();
    }

    @Override
    public List<Member> findAll() {
        List<Member> result = em.createQuery("select m from Member m", Member.class)
                .getResultList();
        return result;
    }
    //객체 자체를 조회하는 것임. SQL이 아님. JPA는 객체지향 쿼리 언어인 JPQL을 사용함.
    //select m from Member m
    //객체를 대상으로 쿼리하는 것임. 테이블을 대상으로 하는 SQL과는 다름.
}
