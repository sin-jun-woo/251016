// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/dto/airline/Ticket.java

// 이 클래스가 속한 패키지를 정의합니다. airline 관련 DTO(Data Transfer Object)들이 모여있습니다.
package com.github.supercoding.web.dto.airline;

// Jackson 라이브러리의 클래스들을 import 합니다. JSON 직렬화/역직렬화 시 필드 이름 변환 규칙을 지정하는 데 사용됩니다.
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
// 데이터베이스 엔티티인 AirlineTicket 클래스를 import 합니다. 이 클래스를 DTO로 변환하기 위해 필요합니다.
import com.github.supercoding.repository.airlineTicket.AirlineTicket;

// Java 8부터 추가된 날짜 및 시간 API의 포맷터를 import 합니다.
import java.time.format.DateTimeFormatter;

// @JsonNaming 어노테이션은 이 클래스가 JSON으로 변환될 때 필드 이름 규칙을 지정합니다.
// PropertyNamingStrategies.SnakeCaseStrategy.class는 Java의 camelCase 필드 이름(예: departureTime)을
// JSON의 snake_case(예: departure_time)로 자동으로 변환해줍니다.
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Ticket {
    // 출발지를 저장하는 private 필드입니다.
    private String depart;
    // 도착지를 저장하는 private 필드입니다.
    private String arrival;
    // 출발 시간을 문자열로 저장하는 private 필드입니다.
    private String departureTime;
    // 돌아오는 시간을 문자열로 저장하는 private 필드입니다.
    private String returnTime;
    // 티켓의 고유 ID를 저장하는 private 필드입니다.
    private Integer ticketId;

    // 매개변수가 없는 기본 생성자입니다.
    // JSON 라이브러리(Jackson 등)가 JSON 데이터를 객체로 변환할 때 필요합니다.
    public Ticket() {
    }

    // 날짜/시간 객체(LocalDateTime)를 "yyyy-MM-dd HH:mm:ss" 형식의 문자열로 변환하기 위한 포맷터입니다.
    // static으로 선언하여 이 클래스의 모든 인스턴스가 공유하도록 합니다.
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // 데이터베이스 엔티티인 AirlineTicket 객체를 받아 Ticket DTO 객체를 생성하는 생성자입니다.
    // 이 과정을 통해 데이터베이스의 데이터를 API 응답에 적합한 형태로 가공합니다.
    public Ticket(AirlineTicket airlineTicket){
        // AirlineTicket 엔티티에서 필요한 데이터를 가져와 Ticket DTO의 필드에 할당합니다.
        this.ticketId = airlineTicket.getTicketId();
        this.depart = airlineTicket.getDepartureLocation();
        this.arrival = airlineTicket.getArrivalLocation();
        // LocalDateTime 타입의 출발 및 도착 시간을 위에서 정의한 formatter를 사용해 문자열로 변환합니다.
        this.departureTime = airlineTicket.getDepartureAt().format(formatter);
        this.returnTime = airlineTicket.getReturnAt().format(formatter);
    }

    // 아래는 각 private 필드의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드들입니다.
    // 이 getter 메소드 이름(예: getDepartureTime)이 @JsonNaming 규칙에 따라 JSON 필드 이름(departure_time)으로 변환됩니다.

    public String getDepart() {
        return depart;
    }

    public String getArrival() {
        return arrival;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getReturnTime() {
        return returnTime;
    }

    public Integer getTicketId() {
        return ticketId;
    }
}
