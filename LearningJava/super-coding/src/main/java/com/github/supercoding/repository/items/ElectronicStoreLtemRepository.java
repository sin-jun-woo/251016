// 패키지 선언: 이 인터페이스가 com.github.supercoding.repository.items 패키지에 속해 있음을 나타냅니다.
package com.github.supercoding.repository.items;

// List 인터페이스를 사용하기 위해 java.util 패키지에서 가져옵니다.
import java.util.List;

// ElectronicStoreLtemRepository 인터페이스 선언
// '전자 상점 아이템 저장소'가 어떤 기능(메소드)들을 가져야 하는지 정의합니다.
// 이 인터페이스를 구현(implements)하는 클래스는 데이터베이스나 메모리에서 실제 데이터 작업을 수행하게 됩니다.
public interface ElectronicStoreLtemRepository {

    /**
     * 모든 아이템 목록을 조회하는 메소드 명세입니다.
     * @return ItemEntity 객체들로 이루어진 리스트(List)
     */
    List<ItemEntity> findAllItems();

    /**
     * 새로운 아이템을 저장하는 메소드 명세입니다.
     * @param itemEntity 저장할 아이템의 정보를 담은 객체
     * @return 저장된 아이템의 고유 ID (Integer)
     */
    Integer saveItem(ItemEntity itemEntity);

    /**
     * 특정 ID를 가진 아이템의 정보를 수정하는 메소드 명세입니다.
     * @param idInt 수정할 아이템의 ID
     * @param itemEntity 새로운 아이템 정보를 담은 객체
     * @return 수정이 완료된 ItemEntity 객체
     */
    ItemEntity updateItemEntity(Integer idInt, ItemEntity itemEntity);

    /**
     * 특정 ID를 가진 아이템을 삭제하는 메소드 명세입니다.
     * @param parseInt 삭제할 아이템의 ID
     */
    void deleteItem(int parseInt);

    /**
     * 특정 ID를 가진 아이템 하나를 조회하는 메소드 명세입니다.
     * @param idInt 조회할 아이템의 ID
     * @return 조회된 ItemEntity 객체. 만약 아이템이 없으면 null을 반환할 수 있습니다.
     */
    ItemEntity findItemById(Integer idInt);

    /**
     * 특정 아이템의 재고를 수정하는 메소드 명세입니다.
     * @param itemId 재고를 수정할 아이템의 ID
     * @param i 새로운 재고 수량
     */
    void updateItemStock(Integer itemId, Integer i);
}
