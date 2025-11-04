package com.batch.rest;

import com.batch.service.BatchService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class BatchController  {

    private final BatchService batchService;

    public BatchController(BatchService batchService) {
        this.batchService = batchService;
    }

    @RequestMapping(method = RequestMethod.GET, path = "/test")
    String testEndpoint() {
        return "test string";
    }

    @RequestMapping(method = RequestMethod.POST, path = "/processbatch")
    String processBatchRequest(@RequestParam("file") MultipartFile file) throws Exception {
        batchService.process(file.getInputStream());
        return "successful";
    }
}
