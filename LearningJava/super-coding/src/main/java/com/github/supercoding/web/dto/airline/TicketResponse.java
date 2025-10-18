// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/dto/airline/TicketResponse.java

// 이 클래스가 속한 패키지를 정의합니다. airline 관련 DTO(Data Transfer Object)들이 모여있습니다.
package com.github.supercoding.web.dto.airline;

// Java의 List 인터페이스를 import 합니다. 여러 개의 Ticket 객체를 담기 위해 사용됩니다.
import java.util.List;

// 'TicketResponse'라는 이름의 public 클래스를 선언합니다.
// 이 클래스는 항공권 목록을 API 응답(Response)으로 보내기 위한 데이터 구조를 정의합니다.
public class TicketResponse {
    // Ticket 객체들을 담을 리스트(List)를 private 필드로 선언합니다.
    // API 응답이 {"tickets": [...]} 와 같은 JSON 형태가 되도록 합니다.
    private List<Ticket> tickets;

    // Ticket 리스트를 매개변수로 받아 tickets 필드를 초기화하는 생성자입니다.
    // 서비스 로직에서 조회한 티켓 목록을 가지고 응답 객체를 생성할 때 사용됩니다.
    public TicketResponse(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    // 매개변수가 없는 기본 생성자입니다.
    // new TicketResponse()와 같이 빈 객체를 생성할 수 있게 해줍니다.
    // 일부 프레임워크(예: Jackson)에서 JSON을 객체로 변환할 때 필요할 수 있습니다.
    public TicketResponse() {
    }

    // private 필드인 tickets의 값을 외부에서 읽을 수 있도록 제공하는 'getter' 메소드입니다.
    public List<Ticket> getTickets() {
        return tickets;
    }
}
