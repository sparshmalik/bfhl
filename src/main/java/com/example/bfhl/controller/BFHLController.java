package com.example.bfhl.controller;

import com.example.bfhl.dto.RequestDTO;
import com.example.bfhl.dto.ResponseDTO;

import com.example.bfhl.service.BFHLService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

@RestController

public class BFHLController {

    @Autowired

    private BFHLService bfhlService;

    @PostMapping("/bfhl")

    public ResponseDTO process(

            @RequestBody RequestDTO request

    ) {

        return bfhlService.processData(request);

    }

}