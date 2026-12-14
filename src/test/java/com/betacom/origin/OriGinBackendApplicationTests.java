package com.betacom.origin;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OriGinBackendApplicationTests {

    @Test
    void contextLoads() {
        OriGinBackendApplication.main(new String[] {"--server.port=0"});
    }
}