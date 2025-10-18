// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/dto/BuyOrder.java

// 이 클래스가 속한 패키지를 정의합니다. dto는 Data Transfer Object의 약자로,
// 계층 간 데이터 전송을 위해 사용되는 객체를 의미합니다.
package com.github.supercoding.web.dto;

// 'BuyOrder'라는 이름의 public 클래스를 선언합니다.
// 이 클래스는 클라이언트가 상품을 구매하기 위해 보내는 주문 정보를 담는 역할을 합니다.
// 예를 들어, "어떤 상품(itemId)을 몇 개(itemNums) 구매하겠다"는 요청 데이터를 이 객체로 받습니다.
public class BuyOrder {
    // 구매할 아이템의 고유 ID를 저장하기 위한 Integer 타입의 private 필드입니다.
    // private으로 선언하여 외부에서 직접 접근하는 것을 막습니다. (캡슐화)
    private Integer itemId;
    // 구매할 아이템의 수량을 저장하기 위한 Integer 타입의 private 필드입니다.
    private Integer itemNums;

    // 매개변수가 없는 기본 생성자입니다.
    // new BuyOrder()와 같이 객체를 생성할 수 있게 해줍니다.
    // JSON 데이터를 Java 객체로 변환하는 라이브러리(예: Jackson)는
    // 객체를 먼저 생성한 후 필드 값을 채우는 경우가 많아 기본 생성자가 필요합니다.
    public BuyOrder() {
    }

    // private 필드인 itemId의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getItemId() {
        return itemId;
    }

    // private 필드인 itemNums의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getItemNums() {
        return itemNums;
    }
}
