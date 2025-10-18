// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/users/UserJdbcTemplateDao.java

// 이 클래스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층입니다.
package com.github.supercoding.repository.users;

// Spring 프레임워크의 어노테이션과 JDBC 관련 클래스들을 import 합니다.
import org.springframework.beans.factory.annotation.Qualifier; // 여러 개의 Bean 중 특정 Bean을 선택하기 위해 사용됩니다.
import org.springframework.jdbc.core.JdbcTemplate; // JDBC를 편리하게 사용하도록 도와주는 Spring의 클래스입니다.
import org.springframework.jdbc.core.RowMapper; // 데이터베이스의 결과(Row)를 Java 객체로 매핑하는 역할을 합니다.
import org.springframework.stereotype.Repository; // 이 클래스가 데이터 접근 계층(Repository)의 컴포넌트임을 나타냅니다.

// @Repository: 이 클래스가 데이터베이스와 상호작용하는 저장소(Repository) 역할을 하는 Bean임을 Spring 컨테이너에 알립니다.
// 데이터베이스 관련 예외를 Spring의 DataAccessException으로 변환해주는 기능도 포함합니다.
@Repository
public class UserJdbcTemplateDao implements UserRepository { // UserRepository 인터페이스를 구현(implements)합니다.

    // Spring의 JdbcTemplate 객체를 담을 필드입니다. SQL 실행, 결과 매핑 등을 처리합니다.
    private JdbcTemplate jdbcTemplate;

    // 생성자를 통한 의존성 주입(Dependency Injection)입니다.
    // @Qualifier("jdbcTemplate2"): Spring 컨테이너에 JdbcTemplate 타입의 Bean이 여러 개 있을 경우,
    // "jdbcTemplate2"라는 이름을 가진 Bean을 주입하도록 명시합니다.
    public UserJdbcTemplateDao(@Qualifier("jdbcTemplate2") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 데이터베이스 조회 결과(ResultSet)의 한 행(row)을 UserEntity 객체로 변환하는 방법을 정의한 RowMapper입니다.
    // static으로 선언하여 이 클래스의 모든 인스턴스가 공유하도록 합니다.
    static RowMapper<UserEntity> userEntityRowMapper = ((rs, rowNums) ->
            // rs (ResultSet)에서 각 컬럼의 데이터를 가져와 UserEntity 객체를 생성하여 반환합니다.
            new UserEntity(
                    rs.getInt("user_id"),           // "user_id" 컬럼의 int 값을 가져옵니다.
                    rs.getNString("user_name"),       // "user_name" 컬럼의 String 값을 가져옵니다.
                    rs.getNString("like_travel_place"),// "like_travel_place" 컬럼의 String 값을 가져옵니다.
                    rs.getNString("phone_num")        // "phone_num" 컬럼의 String 값을 가져옵니다.
            ));


    // UserRepository 인터페이스에 정의된 findUserById 메소드를 실제로 구현합니다.
    @Override
    public UserEntity findUserById(Integer userId) {
        // jdbcTemplate.queryForObject: 단 하나의 결과 행만 반환될 것으로 예상되는 쿼리를 실행합니다.
        // "SELECT * FROM users WHERE user_id = ?": 실행할 SQL 쿼리입니다. '?'는 파라미터 바인딩을 위한 placeholder입니다.
        // userEntityRowMapper: 조회된 결과를 어떤 객체로 매핑할지를 지정합니다.
        // userId: SQL 쿼리의 '?' 위치에 들어갈 값입니다.
        // 만약 쿼리 결과가 없거나 2개 이상이면 예외가 발생합니다.
        return jdbcTemplate.queryForObject("SELECT * FROM users WHERE user_id = ?", userEntityRowMapper, userId);
    }
}
