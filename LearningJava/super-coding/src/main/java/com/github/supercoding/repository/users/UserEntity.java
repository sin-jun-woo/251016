// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/users/UserEntity.java

// 이 클래스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층입니다.
package com.github.supercoding.repository.users;

// 'UserEntity'라는 이름의 public 클래스를 선언합니다.
// 'Entity'는 보통 데이터베이스 테이블의 한 행(row)에 해당하는 데이터를 담는 객체를 의미합니다.
// 이 클래스는 'users' 테이블의 데이터를 표현합니다.
public class UserEntity {
    // 사용자의 고유 ID를 저장하는 private 필드입니다.
    private Integer userId;
    // 사용자의 이름을 저장하는 private 필드입니다.
    private String userName;
    // 사용자가 선호하는 여행지를 저장하는 private 필드입니다.
    private String likeTravelPlace;
    // 사용자의 전화번호를 저장하는 private 필드입니다.
    private String phoneNum;

    // 모든 필드 값을 매개변수로 받아 객체를 생성하고 초기화하는 생성자입니다.
    public UserEntity(Integer userId, String userName, String likeTravelPlace, String phoneNum) {
        this.userId = userId;
        this.userName = userName;
        this.likeTravelPlace = likeTravelPlace;
        this.phoneNum = phoneNum;
    }

    // private 필드인 userId의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getUserId() {
        return userId;
    }

    // 외부에서 private 필드인 userId의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    // private 필드인 userName의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public String getUserName() {
        return userName;
    }

    // 외부에서 private 필드인 userName의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setUserName(String userName) {
        this.userName = userName;
    }

    // private 필드인 likeTravelPlace의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public String getLikeTravelPlace() {
        return likeTravelPlace;
    }

    // 외부에서 private 필드인 likeTravelPlace의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setLikeTravelPlace(String likeTravelPlace) {
        this.likeTravelPlace = likeTravelPlace;
    }

    // private 필드인 phoneNum의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public String getPhoneNum() {
        return phoneNum;
    }

    // 외부에서 private 필드인 phoneNum의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    // Object 클래스의 equals() 메소드를 오버라이드(재정의)합니다.
    // 두 UserEntity 객체가 같은지 비교하는 기준을 'userId' 필드의 값이 같은지로 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 비교하는 객체가 자기 자신이면 무조건 true입니다.
        if (this == o) {
            return true;
        }
        // 2. 비교하는 객체가 UserEntity 타입이 아니거나 null이면 false입니다.
        if (!(o instanceof UserEntity)) {
            return false;
        }
        // 3. 객체를 UserEntity 타입으로 형변환한 후, id가 같은지 비교하여 결과를 반환합니다.
        UserEntity that = (UserEntity) o;

        return userId.equals(that.userId);
    }

    // Object 클래스의 hashCode() 메소드를 오버라이드(재정의)합니다.
    // equals()를 재정의했다면, hashCode()도 반드시 재정의해야 합니다.
    // equals() 비교에 사용된 필드(여기서는 'userId')를 기반으로 해시코드를 생성해야
    // HashSet, HashMap 등에서 객체가 올바르게 동작합니다.
    @Override
    public int hashCode() {
        return userId.hashCode();
    }
}
