// 패키지 선언: 이 클래스가 com.github.supercoding.repository.items 패키지에 속해 있음을 나타냅니다.
package com.github.supercoding.repository.items;

// Spring 프레임워크에서 사용하는 어노테이션과 클래스들을 가져옵니다.
import org.springframework.beans.factory.annotation.Qualifier; // 여러 개의 동일한 타입의 Bean 중에서 특정 Bean을 선택하기 위해 사용
import org.springframework.jdbc.core.JdbcTemplate; // JDBC를 편리하게 사용하기 위한 Spring의 템플릿 클래스
import org.springframework.jdbc.core.RowMapper; // 데이터베이스 결과(ResultSet)의 각 행을 객체로 변환하기 위한 인터페이스
import org.springframework.stereotype.Repository; // 이 클래스가 데이터 접근 계층(DAO)의 컴포넌트임을 Spring에게 알림

import java.util.List; // List 자료구조를 사용하기 위해 가져옴


// @Repository 어노테이션: Spring 프레임워크에게 이 클래스가 데이터 저장소(Repository) 역할을 하는 컴포넌트(Bean)임을 알립니다.
// 이를 통해 Spring이 이 클래스의 객체를 자동으로 생성하고 관리해줍니다.
@Repository
// ElectronicStoreLtemRepository 인터페이스를 구현(implements)합니다.
// 즉, 인터페이스에 정의된 메소드들을 이 클래스에서 실제로 완성해야 합니다.
public class ElectronicStoreItemJdbcDao implements ElectronicStoreLtemRepository {

    // JdbcTemplate: JDBC를 사용하여 데이터베이스 작업을 수행하는 Spring의 핵심 도구입니다.
    // 연결 관리, 예외 처리 등 번거로운 작업을 대신 처리해줍니다.
    private JdbcTemplate jdbcTemplate;

    // RowMapper: 데이터베이스 쿼리 결과(ResultSet)의 한 행(row)을 ItemEntity 객체로 변환(mapping)하는 방법을 정의합니다.
    // static으로 선언하여 이 클래스의 모든 인스턴스가 하나의 RowMapper를 공유하게 하여 효율성을 높입니다.
    // 람다식으로 간결하게 구현되었습니다.
    static RowMapper<ItemEntity> itemEntityRowMapper = (((rs, rowNum) ->
            new ItemEntity(
                    rs.getInt("id"), // ResultSet에서 'id' 컬럼의 int 값을 가져옴
                    rs.getNString("name"), // 'name' 컬럼의 String 값을 가져옴
                    rs.getNString("type"), // 'type' 컬럼의 String 값을 가져옴
                    rs.getInt("price"), // 'price' 컬럼의 int 값을 가져옴
                    rs.getInt("store_id"), // 'store_id' 컬럼의 int 값을 가져옴
                    rs.getInt("stock"), // 'stock' 컬럼의 int 값을 가져옴
                    rs.getNString("cpu"), // 'cpu' 컬럼의 String 값을 가져옴
                    rs.getNString("capacity")))); // 'capacity' 컬럼의 String 값을 가져옴

    // 생성자(Constructor): ElectronicStoreItemJdbcDao 객체가 생성될 때 호출됩니다.
    // Spring의 의존성 주입(Dependency Injection)을 통해 JdbcTemplate 객체를 받아옵니다.
    // @Qualifier("jdbcTemplate1"): 만약 JdbcTemplate 타입의 Bean이 여러 개 있다면, "jdbcTemplate1"이라는 이름을 가진 Bean을 주입하도록 지정합니다.
    public ElectronicStoreItemJdbcDao(@Qualifier("jdbcTemplate1") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 인터페이스의 findAllItems 메소드를 재정의(Override)하여 구현합니다.
    @Override
    public List<ItemEntity> findAllItems() {
        // jdbcTemplate.query: SELECT 쿼리를 실행하고, 결과를 리스트 형태로 반환합니다.
        // "SELECT * FROM item": item 테이블의 모든 데이터를 조회하는 SQL 문입니다.
        // itemEntityRowMapper: 각 행의 데이터를 ItemEntity 객체로 변환하는 방법을 알려줍니다.
        return jdbcTemplate.query("SELECT * FROM item", itemEntityRowMapper);
    }

    // 새로운 아이템을 데이터베이스에 저장하는 메소드입니다.
    @Override
    public Integer saveItem(ItemEntity itemEntity) {
        // jdbcTemplate.update: INSERT, UPDATE, DELETE 등 데이터 변경을 위한 SQL을 실행합니다.
        // '?'는 파라미터 바인딩을 위한 placeholder이며, 뒤따르는 인자들로 순서대로 치환됩니다.
        jdbcTemplate.update("INSERT INTO item(name, type, price, cpu, capacity) VALUES (?, ?, ?, ?, ?)",
                itemEntity.getName(), itemEntity.getType(), itemEntity.getPrice(),
                itemEntity.getCpu(), itemEntity.getCapacity());

        // 방금 저장한 아이템의 ID를 조회하기 위해, 이름(name)으로 다시 검색합니다.
        // jdbcTemplate.queryForObject: 단 하나의 결과 행만 반환하는 쿼리에 사용됩니다.
        ItemEntity itemEntityFound = jdbcTemplate.queryForObject("SELECT * FROM item WHERE name = ?", itemEntityRowMapper, itemEntity.getName());
        // 조회된 아이템 객체에서 ID를 꺼내 반환합니다.
        return itemEntityFound.getId();
    }

    // 특정 ID를 가진 아이템의 정보를 수정하는 메소드입니다.
    @Override
    public ItemEntity updateItemEntity(Integer idInt, ItemEntity itemEntity) {
        // jdbcTemplate.update를 사용하여 특정 id를 가진 행의 데이터를 수정합니다.
        jdbcTemplate.update("UPDATE item " +
                        "SET name = ?, type = ?, price = ?, cpu =?, capacity = ?" +
                        "WHERE id = ?",
                itemEntity.getName(), itemEntity.getType(), itemEntity.getPrice(),
                itemEntity.getCpu(), itemEntity.getCapacity(), idInt);

        // 수정된 아이템 정보를 다시 조회하여 반환합니다.
        return jdbcTemplate.queryForObject("SELECT * FROM item WHERE id = ?", itemEntityRowMapper, idInt);
    }

    // 특정 ID를 가진 아이템을 삭제하는 메소드입니다.
    @Override
    public void deleteItem(int idInt) {
        // jdbcTemplate.update를 사용하여 특정 id를 가진 행을 삭제합니다.
        jdbcTemplate.update("DELETE FROM item WHERE id = ?", idInt);
    }

    // 특정 ID를 가진 아이템 하나를 조회하는 메소드입니다.
    @Override
    public ItemEntity findItemById(Integer idInt) {
        // jdbcTemplate.queryForObject를 사용하여 특정 id를 가진 행을 조회하고 ItemEntity 객체로 변환하여 반환합니다.
        return jdbcTemplate.queryForObject("SELECT * FROM item WHERE id = ?", itemEntityRowMapper, idInt);
    }

    // 특정 아이템의 재고 수량을 수정하는 메소드입니다.
    @Override
    public void updateItemStock(Integer itemId, Integer stock) {
        // jdbcTemplate.update를 사용하여 특정 id를 가진 아이템의 stock 컬럼 값만 수정합니다.
        jdbcTemplate.update("UPDATE item " +
                        "SET stock = ? " +
                        "WHERE id = ?",
                stock, itemId);
    }
}
