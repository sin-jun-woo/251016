// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/reservations/Reservation.java

// 이 클래스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층이며,
// reservations는 예약과 관련된 데이터 처리를 담당함을 나타냅니다.
package com.github.supercoding.repository.reservations;

// Java 8부터 추가된 날짜 및 시간 API를 import 합니다.
import java.time.LocalDateTime;

// 'Reservation'이라는 이름의 public 클래스를 선언합니다.
// 이 클래스는 데이터베이스의 'reservation' 테이블에 있는 하나의 행(row)에 해당하는 데이터를 담는 객체입니다.
public class Reservation {
    // 예약의 고유 ID를 저장하는 private 필드입니다. 데이터베이스에서 자동 생성되는 값입니다.
    private Integer reservationId;
    // 예약을 한 승객의 ID를 저장하는 private 필드입니다.
    private Integer passengerId;
    // 예약된 항공권의 ID를 저장하는 private 필드입니다.
    private Integer airlineTicketId;
    // 예약 상태("대기", "확정", "취소" 등)를 저장하는 private 필드입니다.
    private String reservationStatus;
    // 예약이 생성된 시간을 저장하는 private 필드입니다.
    private LocalDateTime reserveAt;

    // 승객 ID와 항공권 ID를 받아 Reservation 객체를 생성하는 생성자입니다.
    public Reservation(Integer passengerId, Integer airlineTicketId) {
        this.passengerId = passengerId;
        this.airlineTicketId = airlineTicketId;
        // 예약 상태의 초기값을 "대기"로 설정합니다.
        this.reservationStatus = "대기";
        // 예약 시간을 객체가 생성되는 현재 시간으로 설정합니다.
        this.reserveAt = LocalDateTime.now();
    }

    // 아래는 각 private 필드의 값을 외부에서 읽거나 변경할 수 있도록 제공하는 'getter'와 'setter' 메소드들입니다.

    public Integer getReservationId() {
        return reservationId;
    }

    public void setReservationId(Integer reservationId) {
        this.reservationId = reservationId;
    }

    public Integer getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }

    public Integer getAirlineTicketId() {
        return airlineTicketId;
    }

    public void setAirlineTicketId(Integer airlineTicketId) {
        this.airlineTicketId = airlineTicketId;
    }

    public String getReservationStatus() {
        return reservationStatus;
    }

    public void setReservationStatus(String reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    public LocalDateTime getReserveAt() {
        return reserveAt;
    }

    public void setReserveAt(LocalDateTime reserveAt) {
        this.reserveAt = reserveAt;
    }

    // Object 클래스의 equals() 메소드를 오버라이드(재정의)합니다.
    // 두 Reservation 객체가 같은지 비교하는 기준을 'reservationId' 필드의 값이 같은지로 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 비교하는 객체가 자기 자신이면 무조건 true입니다.
        if (this == o) {
            return true;
        }
        // 2. 비교하는 객체가 Reservation 타입이 아니거나 null이면 false입니다.
        if (!(o instanceof Reservation)) {
            return false;
        }

        // 3. 객체를 Reservation 타입으로 형변환한 후, reservationId가 같은지 비교하여 결과를 반환합니다.
        Reservation that = (Reservation) o;

        return reservationId.equals(that.reservationId);
    }

    // Object 클래스의 hashCode() 메소드를 오버라이드(재정의)합니다.
    // equals()를 재정의했다면, hashCode()도 반드시 재정의해야 합니다.
    // equals() 비교에 사용된 필드(여기서는 'reservationId')를 기반으로 해시코드를 생성해야
    // HashSet, HashMap 등에서 객체가 올바르게 동작합니다.
    @Override
    public int hashCode() {
        return reservationId.hashCode();
    }
}
