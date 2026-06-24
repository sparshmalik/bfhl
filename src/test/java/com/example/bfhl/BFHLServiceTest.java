package com.example.bfhl;

import com.example.bfhl.dto.RequestDTO;
import com.example.bfhl.dto.ResponseDTO;
import com.example.bfhl.service.impl.BFHLServiceImpl;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BFHLServiceTest {

    @Test
    void testProcessData() {

        BFHLServiceImpl service = new BFHLServiceImpl();

        RequestDTO request = new RequestDTO();

        request.setData(
                List.of(
                        "2","a","y","4","&","-","*","5","92","b"
                )
        );

        ResponseDTO response = service.processData(request);

        assertEquals("103", response.getSum());

        assertEquals("ByA", response.getConcat_string());

    }

}