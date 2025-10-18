// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/service/AirReservationService.java

// 이 클래스가 속한 패키지를 정의합니다. service 패키지는 비즈니스 로직을 담당하는 클래스들을 포함합니다.
package com.github.supercoding.service;


// Repository 및 DTO 클래스들을 import 합니다.
import com.github.supercoding.repository.airlineTicket.AirlineTicket;
import com.github.supercoding.repository.airlineTicket.AirlineTicketAndFlightInfo;
import com.github.supercoding.repository.airlineTicket.AirlineTicketRepository;
import com.github.supercoding.repository.passenger.Passenger;
import com.github.supercoding.repository.passenger.PassengerRepository;
import com.github.supercoding.repository.reservations.Reservation;
import com.github.supercoding.repository.reservations.ReservationRepository;
import com.github.supercoding.repository.users.UserEntity;
import com.github.supercoding.repository.users.UserRepository;
import com.github.supercoding.web.dto.airline.ReservationRequest;
import com.github.supercoding.web.dto.airline.ReservationResult;
import com.github.supercoding.web.dto.airline.Ticket;
// Spring의 @Service와 @Transactional 어노테이션을 import 합니다.
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Java의 List와 Stream API를 import 합니다.
import java.util.List;
import java.util.stream.Collectors;

// @Service: 이 클래스가 비즈니스 로직을 처리하는 서비스 계층의 컴포넌트임을 Spring 프레임워크에 알립니다.
// Spring 컨테이너는 이 클래스의 인스턴스를 Bean으로 생성하고 관리합니다.
@Service
public class AirReservationService {

    // 데이터베이스의 사용자 정보에 접근하기 위한 Repository 필드입니다.
    private UserRepository userRepository;
    // 데이터베이스의 항공권 정보에 접근하기 위한 Repository 필드입니다.
    private AirlineTicketRepository airlineTicketRepository;
    // 데이터베이스의 승객 정보에 접근하기 위한 Repository 필드입니다.
    private PassengerRepository passengerReposiotry;
    // 데이터베이스의 예약 정보에 접근하기 위한 Repository 필드입니다.
    private ReservationRepository reservationRepository;

    // 생성자를 통한 의존성 주입(Dependency Injection)입니다.
    // Spring이 AirReservationService를 생성할 때, 필요한 Repository 구현체들을 자동으로 주입해줍니다.
    public AirReservationService(UserRepository userRepository, AirlineTicketRepository airlineTicketRepository, PassengerRepository passengerReposiotry, ReservationRepository reservationRepository) {
        this.userRepository = userRepository;
        this.airlineTicketRepository = airlineTicketRepository;
        this.passengerReposiotry = passengerReposiotry;
        this.reservationRepository = reservationRepository;
    }

    // 특정 사용자가 선호하는 여행지의 항공권을 조회하는 메소드입니다.
    public List<Ticket> findUserFavoritePlaceTickets(Integer userId, String ticketType) {
        // 1. userId로 사용자 정보를 조회합니다.
        UserEntity userEntity = userRepository.findUserById(userId);
        // 2. 조회된 사용자 정보에서 선호하는 여행지(likePlace)를 가져옵니다.
        String likePlace = userEntity.getLikeTravelPlace();

        // 3. 선호 여행지와 티켓 종류(ticketType)를 조건으로 항공권 목록을 데이터베이스에서 조회합니다.
        List<AirlineTicket> airlineTickets
                = airlineTicketRepository.findAllAirlineTicketsWithPlaceAndTicketType(likePlace, ticketType);

        // 4. 조회된 AirlineTicket 엔티티 목록을 Stream API를 사용하여 Ticket DTO 목록으로 변환합니다.
        List<Ticket> tickets = airlineTickets.stream().map(Ticket::new).collect(Collectors.toList());
        // 5. 변환된 Ticket DTO 목록을 반환합니다.
        return tickets;
    }

    // @Transactional: 이 메소드 내의 모든 데이터베이스 작업이 하나의 트랜잭션으로 묶입니다.
    // 메소드가 성공적으로 완료되면 모든 변경사항이 커밋(commit)되고,
    // 중간에 예외(RuntimeException)가 발생하면 모든 변경사항이 롤백(rollback)됩니다.
    // transactionManager = "tm2"는 여러 개의 트랜잭션 매니저가 있을 경우 'tm2'라는 이름의 매니저를 사용하도록 지정합니다.
    @Transactional(transactionManager = "tm2")
    public ReservationResult makeReservation(ReservationRequest reservationRequest) {
        // Controller로부터 받은 예약 요청(ReservationRequest)에서 사용자 ID와 항공권 ID를 가져옵니다.
        Integer userId = reservationRequest.getUserId();
        Integer airlineTicketId= reservationRequest.getAirlineTicketId();

        // 1. 사용자 ID를 이용해 승객(Passenger) 정보를 조회합니다.
        Passenger passenger = passengerReposiotry.findPassengerByUserId(userId);
        Integer passengerId= passenger.getPassengerId();

        // 2. 항공권 ID를 이용해 항공권 및 항공편의 상세 정보(가격, 세금 등)를 조회합니다.
        List<AirlineTicketAndFlightInfo> airlineTicketAndFlightInfos
                = airlineTicketRepository.findAllAirLineTicketAndFlightInfo(airlineTicketId);

        // 3. 조회된 승객 ID와 항공권 ID를 사용하여 새로운 예약(Reservation) 객체를 생성합니다.
        Reservation reservation = new Reservation(passengerId, airlineTicketId);
        // 4. 생성된 예약 정보를 데이터베이스에 저장하고, 성공 여부를 반환받습니다.
        Boolean isSuccess = reservationRepository.saveReservation(reservation);

        // 5. 조회된 항공편 상세 정보를 바탕으로 클라이언트에게 응답할 ReservationResult DTO를 생성합니다.
        // Stream API를 사용하여 가격, 추가 요금, 세금, 총액 등의 정보를 추출합니다.
        List<Integer> prices = airlineTicketAndFlightInfos.stream().map(AirlineTicketAndFlightInfo::getPrice).collect(Collectors.toList());
        List<Integer> charges = airlineTicketAndFlightInfos.stream().map(AirlineTicketAndFlightInfo::getCharge).collect(Collectors.toList());
        // tax와 totalPrice는 모든 항공편 정보에서 동일한 값이므로 첫 번째 요소에서 가져옵니다.
        Integer tax = airlineTicketAndFlightInfos.stream().map(AirlineTicketAndFlightInfo::getTax).findFirst().get();
        Integer totalPrice = airlineTicketAndFlightInfos.stream().map(AirlineTicketAndFlightInfo::getTotalPrice).findFirst().get();

        // 6. 추출된 정보와 예약 성공 여부를 담아 ReservationResult 객체를 생성하여 반환합니다.
        return new ReservationResult(prices, charges, tax, totalPrice, isSuccess);
    }
}
