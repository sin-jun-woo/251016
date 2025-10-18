// 패키지 선언: 이 인터페이스가 com.github.supercoding.repository.airlineTicket 패키지에 속해 있음을 나타냅니다.
package com.github.supercoding.repository.airlineTicket;

// List 인터페이스를 사용하기 위해 java.util 패키지에서 가져옵니다.
import java.util.List;

// AirlineTicketRepository 인터페이스 선언
// '항공권 저장소'가 어떤 데이터 조회 기능(메소드)들을 가져야 하는지 정의하는 설계도입니다.
// 이 인터페이스를 구현(implements)하는 클래스는 실제 데이터베이스나 다른 데이터 소스에서 데이터를 가져오는 로직을 담당하게 됩니다.
public interface AirlineTicketRepository {

    /**
     * 특정 목적지(likePlace)와 티켓 종류(ticketType)에 맞는 항공권 목록을 조회하는 메소드 명세입니다.
     * @param likePlace 조회하려는 목적지 또는 장소 이름 (예: "서울", "부산"). 부분 일치 검색을 지원할 수 있습니다.
     * @param ticketType 조회하려는 티켓의 종류 (예: "왕복", "편도").
     * @return 조건에 맞는 AirlineTicket 객체들의 리스트(List). 조건에 맞는 티켓이 없으면 빈 리스트를 반환합니다.
     */
    List<AirlineTicket> findAllAirlineTicketsWithPlaceAndTicketType(String likePlace, String ticketType);

    /**
     * 특정 항공권 ID에 해당하는 항공권 및 항공편 상세 정보를 조회하는 메소드 명세입니다.
     * @param airlineTicketId 조회하려는 항공권의 고유 ID.
     * @return 해당 항공권과 연결된 항공편 정보를 포함하는 AirlineTicketAndFlightInfo 객체들의 리스트(List).
     *         하나의 항공권이 여러 항공편(경유 등)을 포함할 수 있으므로 리스트 형태로 반환됩니다.
     */
    List<AirlineTicketAndFlightInfo> findAllAirLineTicketAndFlightInfo(Integer airlineTicketId);
}
