// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/passenger/Passenger.java

// 이 클래스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층이며,
// passenger는 승객과 관련된 데이터 처리를 담당함을 나타냅니다.
package com.github.supercoding.repository.passenger;

// 'Passenger'라는 이름의 public 클래스를 선언합니다.
// 이 클래스는 데이터베이스의 'passenger' 테이블에 있는 하나의 행(row)에 해당하는 데이터를 담는 객체입니다.
public class Passenger {
    // 승객의 고유 ID를 저장하는 private 필드입니다.
    private Integer passengerId;
    // 승객과 연결된 사용자의 ID를 저장하는 private 필드입니다.
    private Integer userId;
    // 승객의 여권 번호를 저장하는 private 필드입니다.
    private String passportNum;

    // 모든 필드 값을 매개변수로 받아 객체를 생성하고 초기화하는 생성자입니다.
    public Passenger(Integer passengerId, Integer userId, String passportNum) {
        this.passengerId = passengerId;
        this.userId = userId;
        this.passportNum = passportNum;
    }

    // private 필드인 passengerId의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getPassengerId() {
        return passengerId;
    }

    // 외부에서 private 필드인 passengerId의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }

    // private 필드인 userId의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getUserId() {
        return userId;
    }

    // 외부에서 private 필드인 userId의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    // private 필드인 passportNum의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public String getPassportNum() {
        return passportNum;
    }

    // 외부에서 private 필드인 passportNum의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setPassportNum(String passportNum) {
        this.passportNum = passportNum;
    }

    // Object 클래스의 equals() 메소드를 오버라이드(재정의)합니다.
    // 두 Passenger 객체가 같은지 비교하는 기준을 'passengerId' 필드의 값이 같은지로 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 비교하는 객체가 자기 자신이면 무조건 true입니다.
        if (this == o) {
            return true;
        }
        // 2. 비교하는 객체가 Passenger 타입이 아니거나 null이면 false입니다.
        if (!(o instanceof Passenger)) {
            return false;
        }

        // 3. 객체를 Passenger 타입으로 형변환한 후, passengerId가 같은지 비교하여 결과를 반환합니다.
        Passenger passenger = (Passenger) o;

        return passengerId.equals(passenger.passengerId);
    }

    // Object 클래스의 hashCode() 메소드를 오버라이드(재정의)합니다.
    // equals()를 재정의했다면, hashCode()도 반드시 재정의해야 합니다.
    // equals() 비교에 사용된 필드(여기서는 'passengerId')를 기반으로 해시코드를 생성해야
    // HashSet, HashMap 등에서 객체가 올바르게 동작합니다.
    @Override
    public int hashCode() {
        return passengerId.hashCode();
    }
}
