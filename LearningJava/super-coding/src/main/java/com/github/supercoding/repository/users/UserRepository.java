// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/users/UserRepository.java

// 이 인터페이스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층입니다.
package com.github.supercoding.repository.users;

// 'UserRepository'라는 이름의 public 인터페이스를 선언합니다.
// 인터페이스는 특정 데이터(여기서는 User)에 대한 데이터 접근(CRUD) 작업의 규약을 정의하는 역할을 합니다.
// 실제 데이터베이스에 어떻게 접근할지는 이 인터페이스를 구현하는 클래스(예: UserJdbcTemplateRepository)에서 결정됩니다.
public interface UserRepository {
    // 사용자 ID(userId)를 매개변수로 받아 해당하는 사용자 정보(UserEntity)를 찾는 메소드를 정의합니다.
    // 인터페이스의 메소드는 본문(body)이 없으며, 이 인터페이스를 구현하는 클래스에서 실제 동작을 구현해야 합니다.
    UserEntity findUserById(Integer userId);
}
