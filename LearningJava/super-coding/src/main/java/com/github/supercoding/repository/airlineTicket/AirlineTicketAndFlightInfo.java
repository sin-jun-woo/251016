// 패키지 선언: 이 클래스가 com.github.supercoding.repository.airlineTicket 패키지에 속해 있음을 나타냅니다.
package com.github.supercoding.repository.airlineTicket;

// AirlineTicketAndFlightInfo 클래스: 항공권(AirlineTicket)과 항공편(Flight)의 정보를 함께 담는 데이터 객체입니다.
// 주로 여러 테이블을 JOIN한 쿼리 결과를 매핑하는 데 사용됩니다.
public class AirlineTicketAndFlightInfo {
    // --- 필드(멤버 변수) 선언 ---
    // private 접근 제어자를 사용하여 클래스 외부에서의 직접적인 접근을 막고,
    // 아래에 정의된 getter/setter 메소드를 통해서만 값을 읽거나 수정하도록 합니다. (캡슐화)
    private Integer ticketId;   // 항공권 고유 ID
    private Integer price;      // 항공편 가격 (flight_price)
    private Integer charge;     // 유류할증료 등 추가 요금 (charge)
    private Integer tax;        // 세금 (tax)
    private Integer totalPrice; // 총 가격 (total_price)

    // --- 생성자(Constructor) ---
    // 객체를 생성할 때 각 필드의 값을 초기화하는 역할을 합니다.
    // 데이터베이스에서 조회한 값(Double 타입)을 받아 객체의 필드(Integer 타입)에 할당합니다.
    public AirlineTicketAndFlightInfo(Integer ticketId, Double price, Double charge, Double tax, Double totalPrice) {
        this.ticketId = ticketId;
        // Double 타입의 price 값을 intValue() 메소드를 사용하여 정수(Integer)로 변환하여 저장합니다.
        // 이 과정에서 소수점 이하 값은 버려집니다.
        this.price = price.intValue();
        this.charge = charge.intValue();
        this.tax = tax.intValue();
        this.totalPrice = totalPrice.intValue();
    }

    // --- Getter와 Setter 메소드 ---
    // private 필드에 접근하여 값을 가져오거나(Getter) 설정(Setter)하는 역할을 합니다.

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getCharge() {
        return charge;
    }

    public void setCharge(Integer charge) {
        this.charge = charge;
    }

    public Integer getTax() {
        return tax;
    }

    public void setTax(Integer tax) {
        this.tax = tax;
    }

    public Integer getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Integer totalPrice) {
        this.totalPrice = totalPrice;
    }
}
