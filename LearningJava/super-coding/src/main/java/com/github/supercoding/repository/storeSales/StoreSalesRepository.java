// /Users/shin-junwoo/슈퍼코딩/코드 설명/251016/LearningJava/super-coding/src/main/java/com/github/supercoding/repository/storeSales/StoreSalesRepository.java

// 이 인터페이스가 속한 패키지를 정의합니다. repository는 데이터베이스와의 상호작용을 담당하는 계층이며,
// storeSales는 상점 매출과 관련된 데이터 처리를 담당함을 나타냅니다.
package com.github.supercoding.repository.storeSales;

// 'StoreSalesRepository'라는 이름의 public 인터페이스를 선언합니다.
// 이 인터페이스는 상점 매출(StoreSales) 데이터에 대한 데이터베이스 접근(CRUD) 작업의 규약을 정의합니다.
// 실제 데이터베이스에 어떻게 접근할지는 이 인터페이스를 구현하는 클래스에서 결정됩니다.
public interface StoreSalesRepository {
    // 상점 ID(storeId)를 매개변수로 받아 해당하는 상점의 매출 정보(StoreSales)를 찾는 메소드를 정의합니다.
    // 이 메소드를 구현하는 클래스는 storeId를 이용해 데이터베이스에서 StoreSales 데이터를 조회하는 로직을 포함해야 합니다.
    StoreSales findStoreSalesById(Integer storeId);

    // 상점 ID(storeId)와 새로운 매출 총액(stock)을 받아 해당 상점의 매출 정보를 업데이트하는 메소드를 정의합니다.
    // 반환 타입이 void이므로, 이 메소드는 특정 값을 반환하지 않고 데이터 업데이트 작업만 수행합니다.
    // (참고: 두 번째 파라미터 이름이 stock이지만, 실제로는 업데이트될 총 매출액을 의미합니다.)
    void updateSalesAmount(Integer storeId, Integer stock);
}
