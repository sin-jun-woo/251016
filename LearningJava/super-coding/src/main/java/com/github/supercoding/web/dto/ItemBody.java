// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/dto/ItemBody.java

// 이 클래스가 속한 패키지를 정의합니다. dto는 Data Transfer Object의 약자로,
// 계층 간(예: Controller와 Service) 데이터 전송을 위해 사용되는 객체를 의미합니다.
package com.github.supercoding.web.dto;

// 'ItemBody'라는 이름의 public 클래스를 선언합니다.
// 이 클래스는 주로 HTTP 요청의 본문(body)에 담겨 오는 아이템 데이터를 표현하기 위해 사용됩니다.
public class ItemBody {

    // 아이템의 이름을 저장하기 위한 String 타입의 private 필드입니다.
    // private으로 선언하여 외부에서 직접 접근하는 것을 막고, getter를 통해 값을 제공합니다. (캡슐화)
    private String name;
    // 아이템의 종류(예: "전자제품", "식료품")를 저장하기 위한 String 타입의 private 필드입니다.
    private String type;
    // 아이템의 가격을 저장하기 위한 Integer 타입의 private 필드입니다.
    // 기본 타입인 int 대신 참조 타입인 Integer를 사용하면, 가격 정보가 없을 경우 null 값을 가질 수 있습니다.
    private Integer price;
    // 아이템의 상세 사양(Spec)을 저장하기 위한 필드입니다.
    // 'Spec'은 이전에 정의된 또 다른 DTO 클래스로, CPU, 용량 등의 정보를 가집니다.
    // 이처럼 DTO는 다른 DTO를 포함하여 복잡한 데이터 구조(중첩된 JSON 객체 등)를 표현할 수 있습니다.
    private Spec spec;

    // 매개변수가 없는 기본 생성자입니다.
    // new ItemBody()와 같이 객체를 생성할 수 있게 해줍니다.
    // JSON 데이터를 Java 객체로 변환하는 라이브러리(예: Jackson)는
    // 객체를 먼저 생성한 후, getter/setter나 리플렉션을 이용해 필드 값을 채우므로 기본 생성자가 필요합니다.
    public ItemBody() {
    }

    // private 필드인 name의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public String getName() {
        return name;
    }

    // private 필드인 type의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public String getType() {
        return type;
    }

    // private 필드인 price의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getPrice() {
        return price;
    }

    // private 필드인 spec의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Spec getSpec() {
        return spec;
    }
}
