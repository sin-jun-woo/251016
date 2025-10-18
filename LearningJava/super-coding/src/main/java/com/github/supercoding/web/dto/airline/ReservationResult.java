// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/dto/airline/ReservationResult.java

// 이 클래스가 속한 패키지를 정의합니다. airline 관련 DTO(Data Transfer Object)들이 모여있습니다.
package com.github.supercoding.web.dto.airline;

// Jackson 라이브러리의 클래스들을 import 합니다. JSON 필드 이름 변환 규칙을 지정하는 데 사용됩니다.
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

// Java의 List 인터페이스를 import 합니다.
import java.util.List;


// @JsonNaming 어노테이션은 이 클래스가 JSON으로 변환될 때 필드 이름 규칙을 지정합니다.
// PropertyNamingStrategies.SnakeCaseStrategy.class는 Java의 camelCase 필드 이름(예: totalPrice)을
// JSON의 snake_case(예: total_price)로 자동으로 변환해줍니다.
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ReservationResult {
    // 예약된 각 티켓의 기본 가격 목록을 저장하는 private 필드입니다.
    private List<Integer> prices;
    // 각 티켓에 부과된 유류할증료 등 추가 요금 목록을 저장하는 private 필드입니다.
    private List<Integer> charges;
    // 전체 예약에 대한 세금을 저장하는 private 필드입니다.
    private Integer tax;
    // 최종 결제 금액(prices + charges + tax)을 저장하는 private 필드입니다.
    private Integer totalPrice;
    // 예약 성공 여부를 나타내는 boolean 값을 저장하는 private 필드입니다.
    private Boolean success;

    // 모든 필드를 매개변수로 받아 객체를 생성하는 생성자입니다.
    // 서비스 로직에서 계산된 예약 결과를 바탕으로 응답 객체를 만들 때 사용됩니다.
    public ReservationResult(List<Integer> prices, List<Integer> charges, Integer tax, Integer totalPrice, Boolean success) {
        this.prices = prices;
        this.charges = charges;
        this.tax = tax;
        this.totalPrice = totalPrice;
        this.success = success;
    }

    // 매개변수가 없는 기본 생성자입니다.
    // JSON 라이브러리(Jackson 등)가 JSON 데이터를 객체로 변환(역직렬화)할 때 필요합니다.
    public ReservationResult() {
    }

    // 아래는 각 private 필드의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드들입니다.
    // 이 getter 메소드 이름(예: getTotalPrice)이 @JsonNaming 규칙에 따라 JSON 필드 이름(total_price)으로 변환됩니다.

    public List<Integer> getPrices() {
        return prices;
    }

    public List<Integer> getCharges() {
        return charges;
    }

    public Integer getTax() {
        return tax;
    }

    public Integer getTotalPrice() {
        return totalPrice;
    }

    public Boolean getSuccess() {
        return success;
    }
}
