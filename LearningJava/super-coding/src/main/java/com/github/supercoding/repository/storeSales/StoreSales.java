// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/storeSales/StoreSales.java

// 이 클래스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층이며,
// storeSales는 상점 매출과 관련된 데이터 처리를 담당함을 나타냅니다.
package com.github.supercoding.repository.storeSales;

// Java의 Objects 클래스를 import 합니다. equals()와 hashCode() 메소드에서 사용됩니다.
import java.util.Objects;

// 'StoreSales'라는 이름의 public 클래스를 선언합니다.
// 이 클래스는 데이터베이스의 'store_sales' 테이블에 있는 하나의 행(row)에 해당하는 데이터를 담는 객체입니다.
public class StoreSales {
    // 상점의 고유 ID를 저장하는 private 필드입니다.
    private Integer id;
    // 상점의 이름을 저장하는 private 필드입니다.
    private String storeName;
    // 상점의 총 매출액을 저장하는 private 필드입니다.
    private Integer amount;

    // 모든 필드 값을 매개변수로 받아 객체를 생성하고 초기화하는 생성자입니다.
    public StoreSales(Integer id, String storeName, Integer amount) {
        this.id = id;
        this.storeName = storeName;
        this.amount = amount;
    }

    // private 필드인 id의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getId() {
        return id;
    }

    // 외부에서 private 필드인 id의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setId(Integer id) {
        this.id = id;
    }

    // private 필드인 storeName의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public String getStoreName() {
        return storeName;
    }

    // 외부에서 private 필드인 storeName의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    // private 필드인 amount의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getAmount() {
        return amount;
    }

    // 외부에서 private 필드인 amount의 값을 변경할 수 있도록 하는 'setter' 메소드입니다.
    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    // Object 클래스의 equals() 메소드를 오버라이드(재정의)합니다.
    // 두 StoreSales 객체가 같은지 비교하는 기준을 'id' 필드의 값이 같은지로 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 비교 대상이 null이거나 클래스 타입이 다르면 false를 반환합니다.
        if (o == null || getClass() != o.getClass()) return false;
        // 객체를 StoreSales 타입으로 형변환합니다.
        StoreSales that = (StoreSales) o;
        // Objects.equals를 사용하여 두 객체의 id 필드가 같은지 비교합니다. (null-safe)
        return Objects.equals(id, that.id);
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
