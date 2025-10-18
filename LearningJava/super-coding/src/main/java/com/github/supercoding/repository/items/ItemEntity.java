// 패키지 선언: 이 클래스가 com.github.supercoding.repository.items 라는 패키지에 속해 있음을 나타냅니다.
package com.github.supercoding.repository.items;

// ItemEntity 클래스: 아이템(상품)의 정보를 담는 데이터 객체(Entity)입니다.
// 데이터베이스의 아이템 테이블과 1:1로 매핑되는 구조를 가집니다.
public class ItemEntity {
    // --- 필드(멤버 변수) 선언 ---
    // private 접근 제어자를 사용하여 클래스 외부에서 직접 접근하는 것을 막고,
    // 아래에 정의된 getter/setter 메소드를 통해서만 값을 읽거나 수정하도록 합니다. (캡슐화)
    private Integer id;         // 아이템 고유 ID
    private String name;        // 아이템 이름
    private String type;        // 아이템 종류 (예: "노트북", "핸드폰")
    private Integer price;      // 아이템 가격
    private Integer storeId;    // 아이템이 속한 상점(Store)의 ID
    private Integer stock;      // 아이템 재고 수량
    private String cpu;         // (전자기기인 경우) CPU 정보
    private String capacity;    // (전자기기인 경우) 저장용량 정보

    // --- 생성자(Constructor) 1 ---
    // 상점 정보(storeId, stock) 없이 아이템 객체를 생성할 때 사용됩니다.
    // 이 경우 storeId는 null, stock은 0으로 기본값이 설정됩니다.
    public ItemEntity(Integer id, String name, String type, Integer price, String cpu, String capacity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.storeId = null; // storeId는 null로 초기화
        this.stock = 0;      // stock은 0으로 초기화
        this.cpu = cpu;
        this.capacity = capacity;
    }

    // --- 생성자(Constructor) 2 ---
    // 아이템의 모든 정보를 인자로 받아 객체를 생성할 때 사용됩니다.
    public ItemEntity(Integer id, String name, String type, Integer price, Integer storeId, Integer stock, String cpu, String capacity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.storeId = storeId;
        this.stock = stock;
        this.cpu = cpu;
        this.capacity = capacity;
    }

    // --- Getter와 Setter 메소드 ---
    // private 필드에 접근하여 값을 가져오거나(Getter) 설정(Setter)하는 역할을 합니다.

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public Integer getStoreId() {
        return storeId;
    }

    public void setStoreId(Integer storeId) {
        this.storeId = storeId;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    // --- Object 클래스의 메소드 오버라이딩 ---

    // equals() 메소드 재정의
    // 두 ItemEntity 객체가 같은지 비교하는 기준을 설정합니다.
    // 여기서는 'id' 필드 값이 같으면 두 객체를 동일한 것으로 간주합니다.
    @Override
    public boolean equals(Object o) {
        if (this == o) { // 1. 메모리 주소가 같은지 확인 (같은 객체인지)
            return true;
        }
        if (!(o instanceof ItemEntity)) { // 2. 비교 대상이 ItemEntity 타입이 맞는지 확인
            return false;
        }

        ItemEntity that = (ItemEntity) o; // 3. 비교 대상을 ItemEntity 타입으로 형변환

        return id.equals(that.id); // 4. id 값이 같은지 비교하여 결과 반환
    }

    // hashCode() 메소드 재정의
    // 객체의 해시 코드를 반환합니다. equals()를 재정의했다면 반드시 hashCode()도 재정의해야 합니다.
    // equals() 비교에 사용된 필드(여기서는 'id')를 기반으로 해시 코드를 생성해야 일관성이 유지됩니다.
    // (예: HashSet, HashMap 등에서 객체를 올바르게 관리하기 위해 필요)
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
