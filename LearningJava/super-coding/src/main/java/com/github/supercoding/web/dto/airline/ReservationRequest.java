// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/dto/airline/ReservationRequest.java

// 이 클래스가 속한 패키지를 정의합니다. airline 관련 DTO(Data Transfer Object)들이 모여있습니다.
package com.github.supercoding.web.dto.airline;

// Jackson 라이브러리의 클래스들을 import 합니다. JSON 필드 이름 변환 규칙을 지정하는 데 사용됩니다.
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

// @JsonNaming 어노테이션은 이 클래스가 JSON으로 변환될 때 필드 이름 규칙을 지정합니다.
// PropertyNamingStrategies.SnakeCaseStrategy.class는 JSON의 snake_case(예: user_id)를
// Java의 camelCase 필드 이름(예: userId)으로 자동으로 변환해줍니다.
// 클라이언트가 {"user_id": 1, "airline_ticket_id": 100} 과 같은 JSON을 보내면 이 객체로 매핑됩니다.
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ReservationRequest {
    // 예약을 요청하는 사용자의 ID를 저장하는 private 필드입니다.
    private Integer userId;
    // 예약하려는 항공권의 ID를 저장하는 private 필드입니다.
    private Integer airlineTicketId;

    // 매개변수가 없는 기본 생성자입니다.
    // JSON 데이터를 Java 객체로 변환하는 라이브러리(예: Jackson)는
    // 객체를 먼저 생성한 후 필드 값을 채우는 경우가 많아 기본 생성자가 필요합니다.
    public ReservationRequest() {
    }

    // private 필드인 userId의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getUserId() {
        return userId;
    }

    // private 필드인 airlineTicketId의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public Integer getAirlineTicketId() {
        return airlineTicketId;
    }
}
