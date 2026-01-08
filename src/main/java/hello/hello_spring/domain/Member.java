package hello.hello_spring.domain;

import jakarta.persistence.*;

@Entity //JPA가 관리하는 엔티티가 된다.
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //DB가 알아서 id를 생성해주는 전략
    private Long id;
    private String name;

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
}
