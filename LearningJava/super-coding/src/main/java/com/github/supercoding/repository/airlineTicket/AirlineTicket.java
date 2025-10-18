// 패키지 선언: 이 클래스가 com.github.supercoding.repository.airlineTicket 패키지에 속해 있음을 나타냅니다.
package com.github.supercoding.repository.airlineTicket;

// 필요한 클래스들을 가져옵니다.
import java.sql.Date; // 데이터베이스의 DATE 타입과 매핑하기 위한 클래스
import java.time.LocalDateTime; // 날짜와 시간을 함께 표현하는 클래스 (Java 8 이상)

// AirlineTicket 클래스: 항공권의 정보를 담는 데이터 객체(DTO 또는 Entity)입니다.
public class AirlineTicket {
    // --- 필드(멤버 변수) 선언 ---
    // private 접근 제어자를 사용하여 클래스 외부에서의 직접적인 접근을 막고,
    // 아래에 정의된 getter/setter 메소드를 통해서만 값을 읽거나 수정하도록 합니다. (캡슐화)
    private Integer ticketId;           // 항공권 고유 ID
    private String ticketType;          // 티켓 종류 (예: "왕복", "편도")
    private String departureLocation;   // 출발지
    private String arrivalLocation;     // 도착지
    private LocalDateTime departureAt;  // 출발 시각
    private LocalDateTime returnAt;     // 돌아오는 시각 (왕복인 경우)
    private Double tax;                 // 세금
    private Double totalPrice;          // 총 가격

    // --- 생성자(Constructor) 1: 기본 생성자 ---
    // 파라미터 없이 객체를 생성할 수 있게 합니다.
    // 프레임워크(예: JPA, Jackson)에서 객체를 생성할 때 종종 사용됩니다.
    public AirlineTicket() {
    }

    // --- 생성자(Constructor) 2: 모든 필드를 초기화하는 생성자 ---
    // 데이터베이스에서 조회한 데이터를 사용하여 AirlineTicket 객체를 만들 때 주로 사용됩니다.
    public AirlineTicket(Integer ticketId, String ticketType, String departureLocation, String arrivalLocation, Date departureAt, Date returnAt, Double tax, Double totalPrice) {
        this.ticketId = ticketId;
        this.ticketType = ticketType;
        this.departureLocation = departureLocation;
        this.arrivalLocation = arrivalLocation;
        // java.sql.Date(날짜만 있음)를 java.time.LocalDateTime(날짜와 시간)으로 변환합니다.
        // toLocalDate()로 LocalDate로 바꾼 뒤, atStartOfDay()를 호출하여 시간 정보를 자정(00:00:00)으로 설정합니다.
        this.departureAt = departureAt.toLocalDate().atStartOfDay();
        this.returnAt = returnAt.toLocalDate().atStartOfDay();
        this.tax = tax;
        this.totalPrice = totalPrice;
    }

    // --- Getter와 Setter 메소드 ---
    // private 필드에 접근하여 값을 가져오거나(Getter) 설정(Setter)하는 역할을 합니다.

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public String getDepartureLocation() {
        return departureLocation;
    }

    public void setDepartureLocation(String departureLocation) {
        this.departureLocation = departureLocation;
    }

    public String getArrivalLocation() {
        return arrivalLocation;
    }

    public void setArrivalLocation(String arrivalLocation) {
        this.arrivalLocation = arrivalLocation;
    }

    public String getTicketType() {
        return ticketType;
    }

    public void setTicketType(String ticketType) {
        this.ticketType = ticketType;
    }

    public LocalDateTime getDepartureAt() {
        return departureAt;
    }

    public void setDepartureAt(LocalDateTime departureAt) {
        this.departureAt = departureAt;
    }

    public LocalDateTime getReturnAt() {
        return returnAt;
    }

    public void setReturnAt(LocalDateTime returnAt) {
        this.returnAt = returnAt;
    }

    public Double getTax() {
        return tax;
    }

    public void setTax(Double tax) {
        this.tax = tax;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    // --- Object 클래스의 메소드 오버라이딩 ---

    // equals() 메소드 재정의
    // 두 AirlineTicket 객체가 같은지 비교하는 기준을 설정합니다.
    // 여기서는 'ticketId' 필드 값이 같으면 두 객체를 동일한 것으로 간주합니다.
    @Override
    public boolean equals(Object o) {
        if (this == o) { // 1. 메모리 주소가 같은지 확인 (같은 객체인지)
            return true;
        }
        if (!(o instanceof AirlineTicket)) { // 2. 비교 대상이 AirlineTicket 타입이 맞는지 확인
            return false;
        }

        AirlineTicket that = (AirlineTicket) o; // 3. 비교 대상을 AirlineTicket 타입으로 형변환

        return ticketId.equals(that.ticketId); // 4. ticketId 값이 같은지 비교하여 결과 반환
    }

    // hashCode() 메소드 재정의
    // 객체의 해시 코드를 반환합니다. equals()를 재정의했다면 반드시 hashCode()도 재정의해야 합니다.
    // equals() 비교에 사용된 필드(여기서는 'ticketId')를 기반으로 해시 코드를 생성해야 일관성이 유지됩니다.
    // (예: HashSet, HashMap 등에서 객체를 올바르게 관리하기 위해 필요)
    @Override
    public int hashCode() {
        return ticketId.hashCode();
    }
}
