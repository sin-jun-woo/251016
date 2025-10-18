// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/reservations/ReservationJdbcTemplateDao.java

// 이 클래스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층입니다.
package com.github.supercoding.repository.reservations;

// Spring 프레임워크의 어노테이션과 JDBC 관련 클래스들을 import 합니다.
import org.springframework.beans.factory.annotation.Qualifier; // 여러 개의 Bean 중 특정 Bean을 선택하기 위해 사용됩니다.
import org.springframework.jdbc.core.JdbcTemplate; // JDBC를 편리하게 사용하도록 도와주는 Spring의 클래스입니다.
import org.springframework.stereotype.Repository; // 이 클래스가 데이터 접근 계층(Repository)의 컴포넌트임을 나타냅니다.

// java.sql 패키지의 Date와 Timestamp 클래스를 import 합니다. 데이터베이스의 날짜/시간 타입과 매핑하기 위해 사용됩니다.
import java.sql.Date;
import java.sql.Timestamp;

// @Repository: 이 클래스가 데이터베이스와 상호작용하는 저장소(Repository) 역할을 하는 Bean임을 Spring 컨테이너에 알립니다.
// 데이터베이스 관련 예외를 Spring의 DataAccessException으로 변환해주는 기능도 포함합니다.
@Repository
public class ReservationJdbcTemplateDao implements ReservationRepository { // ReservationRepository 인터페이스를 구현(implements)합니다.

    // Spring의 JdbcTemplate 객체를 담을 필드입니다. SQL 실행, 결과 매핑 등을 처리합니다.
    private JdbcTemplate template;

    // 생성자를 통한 의존성 주입(Dependency Injection)입니다.
    // @Qualifier("jdbcTemplate2"): Spring 컨테이너에 JdbcTemplate 타입의 Bean이 여러 개 있을 경우,
    // "jdbcTemplate2"라는 이름을 가진 Bean을 주입하도록 명시합니다.
    public ReservationJdbcTemplateDao(@Qualifier("jdbcTemplate2") JdbcTemplate jdbcTemplate) {
        this.template = jdbcTemplate;
    }

    // ReservationRepository 인터페이스에 정의된 saveReservation 메소드를 실제로 구현합니다.
    @Override
    public Boolean saveReservation(Reservation reservation) {
        // template.update(): INSERT, UPDATE, DELETE와 같이 데이터를 변경하는 SQL을 실행하고, 영향을 받은 행(row)의 수를 반환합니다.
        // SQL 쿼리의 '?' 부분은 이후에 오는 파라미터들로 순서대로 채워집니다.
        Integer rowNums = template.update("INSERT INTO reservation(passenger_id, airline_ticket_id, reservation_status, reserve_at) VALUES (? ,? , ?, ? )",
                reservation.getPassengerId(),       // 첫 번째 '?'에 승객 ID를 설정합니다.
                reservation.getAirlineTicketId(),   // 두 번째 '?'에 항공권 ID를 설정합니다.
                reservation.getReservationStatus(), // 세 번째 '?'에 예약 상태를 설정합니다.
                // 네 번째 '?'에 예약 시간을 설정합니다.
                // reservation.getReserveAt() (LocalDateTime) -> Timestamp -> long(ms) -> java.sql.Date 로 변환하여 DB에 저장합니다.
                new Date(Timestamp.valueOf(reservation.getReserveAt()).getTime()));
        // update 메소드가 반환한 값(영향을 받은 행의 수)이 0보다 크면 true(성공), 아니면 false(실패)를 반환합니다.
        return rowNums > 0;
    }
}
