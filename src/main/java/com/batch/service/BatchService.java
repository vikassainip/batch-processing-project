package com.batch.service;

import com.batch.util.CsvUtil;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

@Service
public class BatchService {

    public BatchService() {

    }

    public void process(InputStream ip) throws IOException {
        ArrayList<String[]> listOfFields = CsvUtil.processCsvInputStream(ip);
    }
}
