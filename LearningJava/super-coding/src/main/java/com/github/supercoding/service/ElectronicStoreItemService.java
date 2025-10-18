// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/service/ElectronicStoreItemService.java

// 이 클래스가 속한 패키지를 정의합니다. service 패키지는 비즈니스 로직을 담당하는 클래스들을 포함합니다.
package com.github.supercoding.service;

// Repository 계층의 클래스들을 import 합니다. 데이터베이스와의 상호작용을 담당합니다.
import com.github.supercoding.repository.items.ElectronicStoreLtemRepository;
import com.github.supercoding.repository.items.ItemEntity;
import com.github.supercoding.repository.storeSales.StoreSales;
import com.github.supercoding.repository.storeSales.StoreSalesRepository;
// DTO(Data Transfer Object) 클래스들을 import 합니다. 계층 간 데이터 전송에 사용됩니다.
import com.github.supercoding.web.dto.BuyOrder;
import com.github.supercoding.web.dto.Item;
import com.github.supercoding.web.dto.ItemBody;
// Spring의 @Service 어노테이션을 import 합니다. 이 클래스가 서비스 계층의 컴포넌트(Bean)임을 나타냅니다.
import org.springframework.stereotype.Service;
// Spring의 트랜잭션 관련 어노테이션을 import 합니다.
import org.springframework.transaction.annotation.Transactional;

// Java의 List와 Stream API를 import 합니다.
import java.util.List;
import java.util.stream.Collectors;

// @Service: 이 클래스가 비즈니스 로직을 처리하는 서비스 계층의 컴포넌트임을 Spring 프레임워크에 알립니다.
// Spring 컨테이너는 이 클래스의 인스턴스를 Bean으로 생성하고 관리합니다.
@Service
public class ElectronicStoreItemService {

    // 데이터베이스의 아이템 정보에 접근하기 위한 Repository 필드입니다.
    private ElectronicStoreLtemRepository electronicStoreLtemRepository;
    // 데이터베이스의 상점 매출 정보에 접근하기 위한 Repository 필드입니다.
    private StoreSalesRepository storeSalesRepository;

    // 생성자를 통한 의존성 주입(Dependency Injection)입니다.
    // Spring이 ElectronicStoreItemService를 생성할 때, 필요한 Repository 구현체들을 자동으로 주입해줍니다.
    public ElectronicStoreItemService(ElectronicStoreLtemRepository electronicStoreLtemRepository, StoreSalesRepository storeSalesRepository) {
        this.electronicStoreLtemRepository = electronicStoreLtemRepository;
        this.storeSalesRepository = storeSalesRepository;
    }

    // 모든 아이템을 조회하는 메소드입니다.
    public List<Item> findAllItem() {
        // Repository를 통해 데이터베이스에서 모든 ItemEntity를 조회합니다.
        List<ItemEntity> itemEntities = electronicStoreLtemRepository.findAllItems();
        // 조회된 ItemEntity 리스트를 Stream API를 사용하여 Item DTO 리스트로 변환합니다.
        List<Item> items = itemEntities.stream()
                .map(Item::new) // 각 ItemEntity를 Item DTO로 매핑합니다. (Item::new는 itemEntity -> new Item(itemEntity)와 동일)
                .collect(Collectors.toList()); // 변환된 Item 객체들을 새로운 List로 수집합니다.
        return items;
    }

    // 새로운 아이템을 저장하는 메소드입니다.
    public Integer saveItem(ItemBody itemBody) {
        // Controller로부터 받은 ItemBody DTO를 데이터베이스에 저장할 ItemEntity 객체로 변환합니다.
        ItemEntity itemEntity = new ItemEntity(null, itemBody.getName(), itemBody.getType(),
                itemBody.getPrice(), itemBody.getSpec().getCpu(), itemBody.getSpec().getCapacity());
        // Repository를 통해 변환된 ItemEntity를 데이터베이스에 저장하고, 생성된 ID를 반환합니다.
        return electronicStoreLtemRepository.saveItem(itemEntity);
    }

    // ID로 특정 아이템 하나를 조회하는 메소드입니다.
    public Item findItemById(String id) {
        // Controller로부터 받은 문자열 ID를 정수(Integer)로 변환합니다.
        Integer idInt = Integer.parseInt(id);
        // Repository를 통해 해당 ID의 ItemEntity를 데이터베이스에서 조회합니다.
        ItemEntity itemEntity = electronicStoreLtemRepository.findItemById(idInt);
        // 조회된 ItemEntity를 클라이언트에게 응답할 Item DTO로 변환합니다.
        Item item = new Item(itemEntity);
        return item;
    }

    // 여러 개의 ID로 아이템 목록을 조회하는 메소드입니다.
    public List<Item> findItemsByIds(List<String> ids) {
        // Repository를 통해 모든 ItemEntity를 조회합니다.
        List<ItemEntity> itemEntities = electronicStoreLtemRepository.findAllItems();
        // 전체 아이템 목록을 스트림으로 변환한 후,
        List<Item> items = itemEntities.stream()
                .map(Item::new) // Item DTO로 변환하고,
                .filter((item -> ids.contains(item.getId()))) // 요청된 ID 목록에 포함된 아이템만 필터링합니다.
                .collect(Collectors.toList()); // 필터링된 결과를 List로 수집합니다.
        return items;
    }

    // ID로 특정 아이템을 삭제하는 메소드입니다.
    public void deleteItem(String id) {
        // 문자열 ID를 정수로 변환합니다.
        Integer idInt = Integer.parseInt(id);
        // Repository를 통해 해당 ID의 아이템을 데이터베이스에서 삭제합니다.
        electronicStoreLtemRepository.deleteItem(idInt);
    }

    // 특정 아이템의 정보를 수정하는 메소드입니다.
    public Item updateItem(String id, ItemBody itemBody) {
        // 수정할 아이템의 ID와 새로운 정보(itemBody)를 사용하여 ItemEntity 객체를 생성합니다.
        ItemEntity itemEntity = new ItemEntity(Integer.valueOf(id), itemBody.getName(), itemBody.getType(), itemBody.getPrice(),
                itemBody.getSpec().getCpu(), itemBody.getSpec().getCapacity());

        // Repository를 통해 데이터베이스의 아이템 정보를 수정하고, 수정된 ItemEntity를 반환받습니다.
        ItemEntity itemEntityUpdated = electronicStoreLtemRepository.updateItemEntity(Integer.valueOf(id), itemEntity);

        // 수정된 ItemEntity를 클라이언트에게 응답할 Item DTO로 변환합니다.
        Item itemUpdated = new Item(itemEntityUpdated);

        return itemUpdated;
    }

    // @Transactional: 이 메소드 내의 모든 데이터베이스 작업이 하나의 트랜잭션으로 묶입니다.
    // 메소드가 성공적으로 완료되면 모든 변경사항이 커밋(commit)되고,
    // 중간에 예외(RuntimeException)가 발생하면 모든 변경사항이 롤백(rollback)됩니다.
    // transactionManager = "tm1"은 여러 개의 트랜잭션 매니저가 있을 경우 특정 매니저를 지정하는 설정입니다.
    @Transactional(transactionManager = "tm1")
    public Integer buyItems(BuyOrder buyOrder) {
        // 1. BuyOrder DTO에서 상품 ID와 구매 수량을 가져옵니다.
        Integer itemId = buyOrder.getItemId();
        Integer itemNums = buyOrder.getItemNums();

        // 2. 상품 ID로 상품 정보를 조회합니다.
        ItemEntity itemEntity = electronicStoreLtemRepository.findItemById(itemId);

        // 상품이 속한 매장이 없으면 예외를 발생시킵니다.
        if(itemEntity.getStoreId() == null) throw new RuntimeException("매장을 찾을 수 없습니다.");
        // 상품의 재고가 0 이하면 예외를 발생시킵니다.
        if(itemEntity.getStock() <= 0) throw new RuntimeException("상품의 재고가 없습니다.");

        // 3. 실제 구매 가능한 수량을 계산합니다. (요청 수량이 재고보다 많으면 재고만큼만 구매)
        Integer successByItemNums;
        if(itemNums >= itemEntity.getStock()) successByItemNums = itemEntity.getStock();
        else successByItemNums = itemNums;

        // 4. 최종 결제 금액을 계산합니다. (실제 구매 수량 * 가격)
        Integer totalPrice = successByItemNums * itemEntity.getPrice();

        // 5. 상품의 재고를 구매한 수량만큼 차감하여 업데이트합니다.
        electronicStoreLtemRepository.updateItemStock(itemId, itemEntity.getStock() - successByItemNums);

        // 특정 조건(4개 구매)에서 강제로 예외를 발생시켜 트랜잭션 롤백을 테스트하기 위한 코드입니다.
        if(successByItemNums == 4) throw new RuntimeException("4개를 구매하는건 허락하지 않습니다.");

        // 6. 상품이 속한 매장의 매출 정보를 조회합니다.
        StoreSales storeSales = storeSalesRepository.findStoreSalesById(itemEntity.getStoreId());
        // 7. 매장의 총 매출액에 이번 거래의 결제 금액을 더하여 업데이트합니다.
        storeSalesRepository.updateSalesAmount(itemEntity.getStoreId(), storeSales.getAmount() + totalPrice);

        // 최종적으로 구매에 성공한 상품 수량을 반환합니다.
        return successByItemNums;
    }
}
