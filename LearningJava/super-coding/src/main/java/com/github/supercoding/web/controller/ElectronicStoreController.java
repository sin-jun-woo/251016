// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/web/controller/ElectronicStoreController.java

// 이 클래스가 속한 패키지를 정의합니다. controller는 웹 요청을 받아 처리하는 역할을 합니다.
package com.github.supercoding.web.controller;

// 서비스 계층의 ElectronicStoreItemService를 import 합니다. 비즈니스 로직을 처리합니다.
import com.github.supercoding.service.ElectronicStoreItemService;
// DTO(Data Transfer Object)들을 import 합니다.
import com.github.supercoding.web.dto.BuyOrder;
import com.github.supercoding.web.dto.Item;
import com.github.supercoding.web.dto.ItemBody;
// Spring Web 관련 어노테이션들을 import 합니다.
import org.springframework.web.bind.annotation.*;

// Java의 List 인터페이스를 import 합니다.
import java.util.List;

// @RestController: 이 클래스가 RESTful API의 엔드포인트(요청을 받는 지점)임을 나타냅니다.
// 이 어노테이션이 붙은 클래스의 메소드들은 view가 아닌 JSON, XML 등의 데이터(HTTP Response Body)를 반환합니다.
@RestController
// @RequestMapping("/api"): 이 컨트롤러 내의 모든 메소드에 대한 공통 URL 경로를 "/api"로 지정합니다.
// 예를 들어, @GetMapping("/items")는 실제로는 "/api/items" 경로에 매핑됩니다.
@RequestMapping("/api")
public class ElectronicStoreController {

    // 비즈니스 로직을 처리할 서비스 계층의 객체를 담을 필드입니다.
    // final로 선언하여 불변성을 보장하는 것이 좋습니다.
    private ElectronicStoreItemService electronicStoreItemService;

    // 생성자(Constructor)를 통한 의존성 주입(Dependency Injection)입니다.
    // Spring 컨테이너가 ElectronicStoreController 객체를 생성할 때, ElectronicStoreItemService의 구현체(Bean)를 자동으로 주입해줍니다.
    public ElectronicStoreController(ElectronicStoreItemService electronicStoreItemService) {
        this.electronicStoreItemService = electronicStoreItemService;
    }

    // @PostMapping("/items"): HTTP POST 요청을 "/api/items" 경로로 매핑합니다. 주로 리소스 생성에 사용됩니다.
    // @RequestBody: 요청 본문(body)에 담겨온 JSON 데이터를 ItemBody 객체로 변환(역직렬화)하여 받습니다.
    public String registerItem(@RequestBody ItemBody itemBody) {
        // 서비스 계층의 saveItem 메소드를 호출하여 아이템을 저장하고, 생성된 ID를 반환받습니다.
        Integer itemId = electronicStoreItemService.saveItem(itemBody);
        // 생성된 아이템의 ID를 포함한 문자열을 응답으로 반환합니다.
        return "ID : " + itemId;
    }

    // @GetMapping("/items"): HTTP GET 요청을 "/api/items" 경로로 매핑합니다. 주로 리소스 목록 조회에 사용됩니다.
    @GetMapping("/items")
    public List<Item> getAllItems() {
        // 서비스 계층을 통해 모든 아이템 목록을 조회하여 반환합니다.
        // 반환된 List<Item> 객체는 Spring에 의해 자동으로 JSON 배열로 변환되어 응답됩니다.
        return electronicStoreItemService.findAllItem();
    }

    // @GetMapping("/items/{id}"): HTTP GET 요청을 "/api/items/{id}"와 같은 경로로 매핑합니다.
    // {id} 부분은 동적으로 변하는 경로 변수(Path Variable)입니다.
    @GetMapping("/items/{id}")
    public Item getItemById(@PathVariable String id) { // @PathVariable: URL 경로의 {id} 값을 메소드 파라미터로 받습니다.
        // 경로 변수로 받은 id를 이용해 특정 아이템을 조회하고 반환합니다.
        return electronicStoreItemService.findItemById(id);
    }

    // @GetMapping("/items-query"): HTTP GET 요청을 "/api/items-query?id=..."와 같은 경로로 매핑합니다.
    @GetMapping("/items-query")
    public Item getItemByQueryId(@RequestParam("id") String id) { // @RequestParam: URL의 쿼리 파라미터(?id=값)를 받습니다.
        // 쿼리 파라미터로 받은 id를 이용해 특정 아이템을 조회하고 반환합니다.
        return electronicStoreItemService.findItemById(id);
    }

    // @GetMapping("/items-queries"): HTTP GET 요청을 "/api/items-queries?id=1&id=2"와 같은 경로로 매핑합니다.
    @GetMapping("/items-queries")
    public List<Item> getItemByQueryId(@RequestParam("id") List<String> ids) { // 같은 이름의 쿼리 파라미터가 여러 개 올 경우 List로 받을 수 있습니다.
        // 쿼리 파라미터로 받은 여러 개의 id를 이용해 여러 아이템을 조회하고 반환합니다.
        return electronicStoreItemService.findItemsByIds(ids);
    }

    // @DeleteMapping("/items/{id}"): HTTP DELETE 요청을 "/api/items/{id}" 경로로 매핑합니다. 주로 리소스 삭제에 사용됩니다.
    @DeleteMapping("/items/{id}")
    public String deleteItemById(@PathVariable String id) {
        // 서비스 계층을 통해 해당 id의 아이템을 삭제합니다.
        electronicStoreItemService.deleteItem(id);
        // 삭제 완료 메시지를 반환합니다.
        return "Object with id =" + id + "has been deleted";
    }

    // @PutMapping("/items/{id}"): HTTP PUT 요청을 "/api/items/{id}" 경로로 매핑합니다. 주로 리소스 전체 수정에 사용됩니다.
    @PutMapping("/items/{id}")
    public Item updateItem(@PathVariable String id, @RequestBody ItemBody itemBody) {
        // id에 해당하는 아이템의 정보를 itemBody의 내용으로 수정하고, 수정된 Item 객체를 반환합니다.
        return electronicStoreItemService.updateItem(id, itemBody);
    }

    // @PostMapping("/items/buy"): HTTP POST 요청을 "/api/items/buy" 경로로 매핑합니다.
    @PostMapping("/items/buy")
    public String buyItem(@RequestBody BuyOrder buyOrder) {
        // 구매 요청(buyOrder)을 서비스 계층에 전달하여 비즈니스 로직을 수행합니다.
        Integer OrderItemNums = electronicStoreItemService.buyItems(buyOrder);
        // 처리 결과를 담은 메시지를 반환합니다.
        return "요청하신 Item 중 " + OrderItemNums + "개를 구매 하였습니다.";
    }
}
