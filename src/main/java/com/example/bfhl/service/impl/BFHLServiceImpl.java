package com.example.bfhl.service.impl;

import com.example.bfhl.dto.RequestDTO;
import com.example.bfhl.dto.ResponseDTO;
import com.example.bfhl.service.BFHLService;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public ResponseDTO processData(RequestDTO request) {

        List<String> odd = new ArrayList<>();

        List<String> even = new ArrayList<>();

        List<String> alphabets = new ArrayList<>();

        List<String> special = new ArrayList<>();

        int sum = 0;

        StringBuilder alphaChars = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                int number = Integer.parseInt(item);

                sum += number;

                if (number % 2 == 0) {

                    even.add(item);

                } else {

                    odd.add(item);

                }

            }

            else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                alphaChars.append(item);

            }

            else {

                special.add(item);

            }

        }

        String reversed = alphaChars.reverse().toString();

        StringBuilder concat = new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {

            char ch = reversed.charAt(i);

            if (i % 2 == 0) {

                concat.append(
                        Character.toUpperCase(ch)
                );

            }

            else {

                concat.append(
                        Character.toLowerCase(ch)
                );

            }

        }

        return ResponseDTO.builder()

                .success(true)

                .user_id("sparsh_malik_10032005")

                .email("sparshmalik82@gmail.com")

                .roll_number("2310991345")

                .odd_numbers(odd)

                .even_numbers(even)

                .alphabets(alphabets)

                .special_characters(special)

                .sum(String.valueOf(sum))

                .concat_string(concat.toString())

                .build();

    }

}