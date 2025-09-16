package com.hupi.hupiaiagent.rag;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class devOpsAppDocumentLoaderTest {

    @Resource
    private DevOpsAppDocumentLoader devOpsAppDocumentLoader;

    @Test
    void loadMarkdowns() {
        devOpsAppDocumentLoader.loadMarkdowns();
    }
}