// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/storeSales/StoreSalesJdbcTemplateDao.java

// 이 클래스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층입니다.
package com.github.supercoding.repository.storeSales;

// import org.apache.catalina.Store; // (주석: 이 import는 사용되지 않으며, StoreSales 클래스를 import해야 할 것으로 보입니다.)
// Spring 프레임워크의 어노테이션과 JDBC 관련 클래스들을 import 합니다.
import org.springframework.beans.factory.annotation.Qualifier; // 여러 개의 Bean 중 특정 Bean을 선택하기 위해 사용됩니다.
import org.springframework.jdbc.core.JdbcTemplate; // JDBC를 편리하게 사용하도록 도와주는 Spring의 클래스입니다.
import org.springframework.jdbc.core.RowMapper; // 데이터베이스의 결과(Row)를 Java 객체로 매핑하는 역할을 합니다.
import org.springframework.stereotype.Repository; // 이 클래스가 데이터 접근 계층(Repository)의 컴포넌트임을 나타냅니다.

// @Repository: 이 클래스가 데이터베이스와 상호작용하는 저장소(Repository) 역할을 하는 Bean임을 Spring 컨테이너에 알립니다.
// 데이터베이스 관련 예외를 Spring의 DataAccessException으로 변환해주는 기능도 포함합니다.
@Repository
public class StoreSalesJdbcTemplateDao implements StoreSalesRepository { // StoreSalesRepository 인터페이스를 구현(implements)합니다.

    // Spring의 JdbcTemplate 객체를 담을 필드입니다. SQL 실행, 결과 매핑 등을 처리합니다.
    private JdbcTemplate jdbcTemplate;

    // 생성자를 통한 의존성 주입(Dependency Injection)입니다.
    // @Qualifier("jdbcTemplate1"): Spring 컨테이너에 JdbcTemplate 타입의 Bean이 여러 개 있을 경우,
    // "jdbcTemplate1"이라는 이름을 가진 Bean을 주입하도록 명시합니다.
    public StoreSalesJdbcTemplateDao(@Qualifier("jdbcTemplate1") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 데이터베이스 조회 결과(ResultSet)의 한 행(row)을 StoreSales 객체로 변환하는 방법을 정의한 RowMapper입니다.
    // static으로 선언하여 이 클래스의 모든 인스턴스가 공유하도록 합니다.
    static RowMapper<StoreSales> storeSalesRowMapper = (((rs, rowNum) ->
            // rs (ResultSet)에서 각 컬럼의 데이터를 가져와 StoreSales 객체를 생성하여 반환합니다.
            new StoreSales(
                    rs.getInt("id"),           // "id" 컬럼의 int 값을 가져옵니다.
                    rs.getNString("store_name"), // "store_name" 컬럼의 String 값을 가져옵니다.
                    rs.getInt("amount")        // "amount" 컬럼의 int 값을 가져옵니다.
            )
    ));

    // StoreSalesRepository 인터페이스에 정의된 findStoreSalesById 메소드를 실제로 구현합니다.
    @Override
    public StoreSales findStoreSalesById(Integer storeId) {
        // jdbcTemplate.queryForObject: 단 하나의 결과 행만 반환될 것으로 예상되는 쿼리를 실행합니다.
        // "SELECT * FROM store_sales WHERE id = ?": 실행할 SQL 쿼리입니다. '?'는 파라미터 바인딩을 위한 placeholder입니다.
        // storeSalesRowMapper: 조회된 결과를 어떤 객체로 매핑할지를 지정합니다.
        // storeId: SQL 쿼리의 '?' 위치에 들어갈 값입니다.
        return jdbcTemplate.queryForObject("SELECT * FROM store_sales WHERE id = ?", storeSalesRowMapper, storeId);
    }

    // StoreSalesRepository 인터페이스에 정의된 updateSalesAmount 메소드를 실제로 구현합니다.
    @Override
    public void updateSalesAmount(Integer storeId, Integer amount) {
        // jdbcTemplate.update: INSERT, UPDATE, DELETE와 같이 데이터를 변경하는 SQL을 실행합니다.
        // 첫 번째 인자로 실행할 SQL 쿼리를, 그 이후 인자들로 '?'에 순서대로 바인딩될 값들을 전달합니다.
        jdbcTemplate.update("UPDATE store_sales " +
                        "SET amount = ? " +
                        "WHERE id = ?",
                amount, storeId);
    }
}
