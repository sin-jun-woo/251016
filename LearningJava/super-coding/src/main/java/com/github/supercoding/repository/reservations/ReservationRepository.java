// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/reservations/ReservationRepository.java

// 이 인터페이스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층이며,
// reservations는 예약과 관련된 데이터 처리를 담당함을 나타냅니다.
package com.github.supercoding.repository.reservations;

// 'ReservationRepository'라는 이름의 public 인터페이스를 선언합니다.
// 이 인터페이스는 예약(Reservation) 데이터에 대한 데이터베이스 접근(CRUD) 작업의 규약을 정의합니다.
// 실제 데이터베이스에 어떻게 접근할지는 이 인터페이스를 구현하는 클래스에서 결정됩니다.
public interface ReservationRepository {
    // Reservation 객체를 매개변수로 받아 데이터베이스에 저장하는 메소드를 정의합니다.
    // 저장 성공 여부를 Boolean 값으로 반환하도록 규정합니다. (예: true는 성공, false는 실패)
    // 이 메소드를 구현하는 클래스는 Reservation 데이터를 DB에 INSERT하는 로직을 포함해야 합니다.
    Boolean saveReservation(Reservation reservation);
}
