package com.cafe.saleshub.adapter.out.external.toss;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(
    name = "tossPosApiClient",
    url = "${toss.pos.api.base-url}",
    configuration = TossFeignConfig.class
)
public interface TossPosApiClient {

    // Toss POS API 엔드포인트들이 여기에 정의될 예정

}
