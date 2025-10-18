// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/dto/Spec.java

// 이 클래스가 속한 패키지를 정의합니다. dto는 Data Transfer Object의 약자로,
// 계층 간(예: Controller와 Service) 데이터 전송을 위해 사용되는 객체를 의미합니다.
package com.github.supercoding.web.dto;

// 'Spec'이라는 이름의 public 클래스를 선언합니다.
// 'Spec'은 'specification'(사양)의 줄임말로, 제품의 사양 정보를 담는 역할을 합니다.
public class Spec {
    // CPU 정보를 저장하기 위한 String 타입의 private 필드(멤버 변수)입니다.
    // private으로 선언하여 외부에서 직접 접근하는 것을 막습니다. (캡슐화)
    private String cpu;
    // 용량(예: RAM, 저장 공간) 정보를 저장하기 위한 String 타입의 private 필드입니다.
    private String capacity;

    // 매개변수가 없는 기본 생성자입니다.
    // new Spec()와 같이 객체를 생성할 수 있게 해줍니다.
    // 일부 프레임워크(예: Jackson, JPA)에서는 객체 생성을 위해 기본 생성자가 필요합니다.
    public Spec() {
    }

    // cpu와 capacity 값을 매개변수로 받아 필드를 초기화하는 생성자입니다.
    // new Spec("M1", "16GB")와 같이 객체 생성과 동시에 값을 설정할 수 있습니다.
    public Spec(String cpu, String capacity) {
        this.cpu = cpu;
        this.capacity = capacity;
    }

    // private 필드인 cpu의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public String getCpu() {
        return cpu;
    }

    // private 필드인 capacity의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public String getCapacity() {
        return capacity;
    }
}
