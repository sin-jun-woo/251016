// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/dto/Item.java

// 이 클래스가 속한 패키지를 정의합니다. dto는 Data Transfer Object의 약자로,
// 계층 간 데이터 전송을 위해 사용되는 객체를 의미합니다.
package com.github.supercoding.web.dto;

// 데이터베이스의 ItemEntity 객체를 import 합니다.
// 이 클래스는 ItemEntity를 DTO인 Item으로 변환하는 데 사용됩니다.
import com.github.supercoding.repository.items.ItemEntity;

// Objects 클래스를 import 합니다. hashCode() 메소드에서 사용됩니다.
import java.util.Objects;

// 'Item'이라는 이름의 public 클래스를 선언합니다.
// 이 클래스는 클라이언트(예: 웹 브라우저)에게 보여주거나,
// 비즈니스 로직 내에서 아이템 데이터를 다루기 위한 DTO(Data Transfer Object)입니다.
public class Item {
    // 아이템의 고유 식별자(ID)를 저장하는 String 타입의 private 필드입니다.
    // 데이터베이스에서는 숫자(Integer/Long)일 수 있지만, API 응답에서는 문자열로 통일하는 경우가 많습니다.
    private String id;
    // 아이템의 이름을 저장하는 String 타입의 private 필드입니다.
    private String name;
    // 아이템의 종류를 저장하는 String 타입의 private 필드입니다.
    private String type;
    // 아이템의 가격을 저장하는 Integer 타입의 private 필드입니다.
    private Integer price;
    // 아이템의 상세 사양을 저장하는 Spec 타입의 private 필드입니다.
    private Spec spec;

    // 매개변수가 없는 기본 생성자입니다.
    // 일부 프레임워크나 라이브러리에서 객체 생성을 위해 필요합니다.
    public Item() {
    }

    // ID와 ItemBody 객체를 받아 Item 객체를 생성하는 생성자입니다.
    // 주로 클라이언트로부터 받은 요청 데이터(ItemBody)에 서버에서 생성한 ID를 결합하여
    // 완전한 Item 객체를 만들 때 사용됩니다.
    public Item(Integer id, ItemBody itemBody) {
        this.id = String.valueOf(id); // 숫자 ID를 문자열로 변환하여 저장합니다.
        this.name = itemBody.getName();
        this.type = itemBody.getType();
        this.price = itemBody.getPrice();
        this.spec = itemBody.getSpec();
    }

    // 아이템의 모든 속성을 개별적으로 받아 Item 객체를 생성하는 생성자입니다.
    // 테스트 코드나 다른 데이터를 조합하여 Item을 만들어야 할 때 유용합니다.
    // cpu와 capacity 정보를 받아 내부적으로 Spec 객체를 생성합니다.
    public Item(String id, String name, String type, Integer price, String cpu, String capacity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.spec = new Spec(cpu, capacity); // Spec 객체를 직접 생성하여 필드에 할당합니다.
    }

    // 데이터베이스 계층의 ItemEntity 객체를 받아 Item DTO 객체를 생성하는 생성자입니다.
    // 이는 데이터베이스의 데이터를 서비스 계층이나 표현 계층(Controller)에서 사용하기 적합한 형태로
    // 변환하는 일반적인 패턴입니다. (Entity -> DTO 변환)
    public Item(ItemEntity itemEntity) {
        this.id = String.valueOf(itemEntity.getId());
        this.name = itemEntity.getName();
        this.type = itemEntity.getType();
        this.price = itemEntity.getPrice();
        this.spec = new Spec(itemEntity.getCpu(), itemEntity.getCapacity());
    }

    // 아래는 각 private 필드의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드들입니다.

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public Integer getPrice() {
        return price;
    }

    public Spec getSpec() {
        return spec;
    }

    // Object 클래스의 equals() 메소드를 오버라이드(재정의)합니다.
    // 두 Item 객체가 같은지 비교하는 기준을 'id' 필드의 값이 같은지로 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 비교하는 객체가 자기 자신이면 무조건 true입니다.
        if (this == o) {
            return true;
        }
        // 2. 비교하는 객체가 Item 타입이 아니거나 null이면 false입니다.
        if (!(o instanceof Item)) {
            return false;
        }
        // 3. 객체를 Item 타입으로 형변환한 후, id가 같은지 비교하여 결과를 반환합니다.
        Item item = (Item) o;
        return id.equals(item.id);
    }

    // Object 클래스의 hashCode() 메소드를 오버라이드(재정의)합니다.
    // equals()를 재정의했다면, hashCode()도 반드시 재정의해야 합니다.
    // equals() 비교에 사용된 필드(여기서는 'id')를 기반으로 해시코드를 생성해야
    // HashSet, HashMap 등에서 객체가 올바르게 동작합니다.
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
