// 패키지 선언: 이 클래스가 com.github.supercoding.repository.airlineTicket 패키지에 속해 있음을 나타냅니다.
package com.github.supercoding.repository.airlineTicket;

// Spring 프레임워크에서 사용하는 어노테이션과 클래스들을 가져옵니다.
import org.springframework.beans.factory.annotation.Qualifier; // 여러 개의 동일한 타입의 Bean 중에서 특정 Bean을 선택하기 위해 사용
import org.springframework.jdbc.core.JdbcTemplate; // JDBC를 편리하게 사용하기 위한 Spring의 템플릿 클래스
import org.springframework.jdbc.core.RowMapper; // 데이터베이스 결과(ResultSet)의 각 행을 객체로 변환하기 위한 인터페이스
import org.springframework.stereotype.Repository; // 이 클래스가 데이터 접근 계층(DAO)의 컴포넌트임을 Spring에게 알림

import java.util.List; // List 자료구조를 사용하기 위해 가져옴

// @Repository 어노테이션: Spring 프레임워크에게 이 클래스가 데이터 저장소(Repository) 역할을 하는 컴포넌트(Bean)임을 알립니다.
// Spring이 이 클래스의 객체를 자동으로 생성하고 관리(IoC)해줍니다.
@Repository
// AirlineTicketRepository 인터페이스를 구현(implements)합니다.
// 즉, 인터페이스에 정의된 메소드들을 이 클래스에서 실제로 완성해야 합니다.
public class AirlineTicketJdbcTemplateDao implements AirlineTicketRepository {

    // JdbcTemplate: JDBC를 사용하여 데이터베이스 작업을 수행하는 Spring의 핵심 도구입니다.
    private JdbcTemplate jdbcTemplate;

    // 생성자(Constructor): AirlineTicketJdbcTemplateDao 객체가 생성될 때 호출됩니다.
    // Spring의 의존성 주입(Dependency Injection)을 통해 JdbcTemplate 객체를 받아옵니다.
    // @Qualifier("jdbcTemplate2"): 만약 JdbcTemplate 타입의 Bean이 여러 개 있다면, "jdbcTemplate2"라는 이름을 가진 Bean을 주입하도록 지정합니다.
    public AirlineTicketJdbcTemplateDao(@Qualifier("jdbcTemplate2") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper 1: 데이터베이스 쿼리 결과(ResultSet)의 한 행(row)을 AirlineTicket 객체로 변환(mapping)하는 방법을 정의합니다.
    // static으로 선언하여 이 클래스의 모든 인스턴스가 하나의 RowMapper를 공유하게 하여 효율성을 높입니다.
    static RowMapper<AirlineTicket> airlineTicketRowMapper = (((rs, rowNum) ->
            new AirlineTicket(
                    rs.getInt("ticket_id"),          // ResultSet에서 'ticket_id' 컬럼의 int 값을 가져옴
                    rs.getString("ticket_type"),     // 'ticket_type' 컬럼의 String 값을 가져옴
                    rs.getNString("departure_loc"),  // 'departure_loc' 컬럼의 String 값을 가져옴
                    rs.getNString("arrival_loc"),    // 'arrival_loc' 컬럼의 String 값을 가져옴
                    rs.getDate("departure_at"),      // 'departure_at' 컬럼의 Date 값을 가져옴
                    rs.getDate("return_at"),         // 'return_at' 컬럼의 Date 값을 가져옴
                    rs.getDouble("tax"),             // 'tax' 컬럼의 double 값을 가져옴
                    rs.getDouble("total_price")      // 'total_price' 컬럼의 double 값을 가져옴
            )
    ));

    // RowMapper 2: JOIN 쿼리 결과를 AirlineTicketAndFlightInfo 객체로 변환하는 방법을 정의합니다.
    static RowMapper<AirlineTicketAndFlightInfo> airlineTicketAndFlightInfoRowMapper
            = (((rs, rowNum) ->
            new AirlineTicketAndFlightInfo(
                    rs.getInt("A.ticket_id"),      // airline_ticket 테이블(별칭 A)의 'ticket_id' 컬럼 값을 가져옴
                    rs.getDouble("F.flight_price"),  // flight 테이블(별칭 F)의 'flight_price' 컬럼 값을 가져옴
                    rs.getDouble("F.charge"),        // flight 테이블(별칭 F)의 'charge' 컬럼 값을 가져옴
                    rs.getDouble("A.tax"),           // airline_ticket 테이블(별칭 A)의 'tax' 컬럼 값을 가져옴
                    rs.getDouble("A.total_price")    // airline_ticket 테이블(별칭 A)의 'total_price' 컬럼 값을 가져옴
            )
    ));

    // 인터페이스의 findAllAirlineTicketsWithPlaceAndTicketType 메소드를 재정의(Override)하여 구현합니다.
    @Override
    public List<AirlineTicket> findAllAirlineTicketsWithPlaceAndTicketType(String likePlace, String ticketType) {
        // jdbcTemplate.query: SELECT 쿼리를 실행하고, 결과를 리스트 형태로 반환합니다.
        // "SELECT * FROM airline_ticket WHERE arrival_loc = ? AND ticket_type = ?"
        //   -> airline_ticket 테이블에서 도착지(arrival_loc)와 티켓 종류(ticket_type)가 일치하는 모든 데이터를 조회하는 SQL 문입니다.
        // '?' placeholder는 뒤따르는 likePlace, ticketType 인자로 순서대로 치환됩니다.
        // airlineTicketRowMapper: 각 행의 데이터를 AirlineTicket 객체로 변환하는 방법을 알려줍니다.
        return jdbcTemplate.query("SELECT * FROM airline_ticket " +
                "WHERE arrival_loc = ? AND ticket_type = ?", airlineTicketRowMapper, likePlace, ticketType);
    }

    // 인터페이스의 findAllAirLineTicketAndFlightInfo 메소드를 재정의(Override)하여 구현합니다.
    @Override
    public List<AirlineTicketAndFlightInfo> findAllAirLineTicketAndFlightInfo(Integer airlineTicketId) {
        // jdbcTemplate.query를 사용하여 JOIN 쿼리를 실행합니다.
        // "SELECT A.ticket_id, ... FROM airline_ticket A INNER JOIN flight F ON A.ticket_id = F.ticket_id WHERE A.ticket_id = ?"
        //   -> airline_ticket 테이블(별칭 A)과 flight 테이블(별칭 F)을 ticket_id를 기준으로 INNER JOIN 합니다.
        //   -> 특정 airlineTicketId에 해당하는 항공권과 연결된 항공편 정보를 함께 조회합니다.
        // airlineTicketAndFlightInfoRowMapper: JOIN된 결과 행을 AirlineTicketAndFlightInfo 객체로 변환합니다.
        return jdbcTemplate.query("SELECT A.ticket_id, A.tax, A.total_price, F.flight_price, F.charge " +
                "    FROM airline_ticket A " +
                "         INNER JOIN flight F " +
                "         ON A.ticket_id = F.ticket_id " +
                "     WHERE A.ticket_id = ?", airlineTicketAndFlightInfoRowMapper, airlineTicketId);
    }
}
