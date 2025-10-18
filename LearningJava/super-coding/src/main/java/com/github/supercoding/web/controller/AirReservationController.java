// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/controller/AirReservationController.java

// 이 클래스가 속한 패키지를 정의합니다. controller는 웹 요청을 받아 처리하는 역할을 합니다.
package com.github.supercoding.web.controller;


// 서비스 계층의 AirReservationService를 import 합니다. 항공권 예약 관련 비즈니스 로직을 처리합니다.
import com.github.supercoding.service.AirReservationService;
// 항공권 예약 관련 DTO(Data Transfer Object)들을 import 합니다.
import com.github.supercoding.web.dto.airline.ReservationRequest;
import com.github.supercoding.web.dto.airline.ReservationResult;
import com.github.supercoding.web.dto.airline.Ticket;
import com.github.supercoding.web.dto.airline.TicketResponse;
// Spring Web 관련 어노테이션들을 import 합니다.
import org.springframework.web.bind.annotation.*;

// Java의 List 인터페이스를 import 합니다.
import java.util.List;

// @RestController: 이 클래스가 RESTful API의 엔드포인트(요청을 받는 지점)임을 나타냅니다.
// 이 어노테이션이 붙은 클래스의 메소드들은 JSON, XML 등의 데이터(HTTP Response Body)를 반환합니다.
@RestController
// @RequestMapping("/v1/api/air-reservation"): 이 컨트롤러 내의 모든 메소드에 대한 공통 URL 경로를 지정합니다.
// 예를 들어, @GetMapping("/tickets")는 실제로는 "/v1/api/air-reservation/tickets" 경로에 매핑됩니다.
@RequestMapping("/v1/api/air-reservation")
public class AirReservationController {

    // 비즈니스 로직을 처리할 서비스 계층의 객체를 담을 필드입니다.
    private AirReservationService airReservationService;

    // 생성자(Constructor)를 통한 의존성 주입(Dependency Injection)입니다.
    // Spring 컨테이너가 AirReservationController 객체를 생성할 때, AirReservationService의 구현체(Bean)를 자동으로 주입해줍니다.
    public AirReservationController(AirReservationService airReservationService) {
        this.airReservationService = airReservationService;
    }

    // @GetMapping("/tickets"): HTTP GET 요청을 "/v1/api/air-reservation/tickets" 경로로 매핑합니다.
    // 주로 리소스 목록 조회에 사용됩니다.
    @GetMapping("/tickets")
    // @RequestParam: URL의 쿼리 파라미터(예: ?user-Id=1&airline-ticket-type=FirstClass)를 메소드의 파라미터로 받습니다.
    public TicketResponse findAirlineTickets(@RequestParam("user-Id") Integer userId,
                                             @RequestParam("airline-ticket-type") String ticketType ){
        // 서비스 계층의 메소드를 호출하여 사용자와 티켓 타입에 맞는 항공권 목록을 조회합니다.
        List<Ticket> tickets = airReservationService.findUserFavoritePlaceTickets(userId, ticketType);
        // 조회된 티켓 목록을 TicketResponse 객체로 감싸서 반환합니다.
        // 이 객체는 Spring에 의해 자동으로 JSON 형식으로 변환되어 클라이언트에게 응답됩니다.
        return new TicketResponse(tickets);
    }

    // @PostMapping("/reservations"): HTTP POST 요청을 "/v1/api/air-reservation/reservations" 경로로 매핑합니다.
    // 주로 리소스 생성(여기서는 '예약' 생성)에 사용됩니다.
    @PostMapping("/reservations")
    // @RequestBody: 요청 본문(body)에 담겨온 JSON 데이터를 ReservationRequest 객체로 변환(역직렬화)하여 받습니다.
    public ReservationResult makeReservation(@RequestBody ReservationRequest reservationRequest){
        // 서비스 계층에 예약 요청 데이터를 전달하고, 처리된 예약 결과(ReservationResult)를 반환받습니다.
        // 이 결과 객체 또한 JSON으로 변환되어 클라이언트에게 응답됩니다.
        return airReservationService.makeReservation(reservationRequest);
    }
}
