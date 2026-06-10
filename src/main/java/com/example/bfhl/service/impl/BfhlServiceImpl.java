package com.example.bfhl.service.impl;

import com.example.bfhl.dto.BfhlRequest;
import com.example.bfhl.dto.BfhlResponse;
import com.example.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    // 🔴 Replace these with YOUR actual details
    private static final String FULL_NAME = "Chintan_Pradhan";
    private static final String DOB       = "15092004";
    private static final String EMAIL     = "chintan.pradhan.btech2023@sitpune.edu.in";
    private static final String ROLL      = "23070122077";

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> data = request.getData();

        List<String> evens    = new ArrayList<>();
        List<String> odds     = new ArrayList<>();
        List<String> alphas   = new ArrayList<>();
        List<String> specials = new ArrayList<>();
        long sum = 0;
        StringBuilder allAlphaChars = new StringBuilder();

        for (String item : data) {
            if (isNumber(item)) {
                long num = Long.parseLong(item);
                sum += num;
                if (num % 2 == 0) evens.add(item);
                else odds.add(item);
            } else if (isAlpha(item)) {
                alphas.add(item.toUpperCase());
                // collect every char for concat
                for (char c : item.toCharArray()) {
                    allAlphaChars.append(c);
                }
            } else {
                specials.add(item);
            }
        }

        String concat = buildConcatString(allAlphaChars.toString());

        BfhlResponse response = new BfhlResponse();
        response.setSuccess(true);
        response.setUserId(FULL_NAME + "_" + DOB);
        response.setEmail(EMAIL);
        response.setRollNumber(ROLL);
        response.setOddNumbers(odds);
        response.setEvenNumbers(evens);
        response.setAlphabets(alphas);
        response.setSpecialCharacters(specials);
        response.setSum(String.valueOf(sum));
        response.setConcatString(concat);

        return response;
    }

    private boolean isNumber(String s) {
        try { Long.parseLong(s); return true; }
        catch (NumberFormatException e) { return false; }
    }

    private boolean isAlpha(String s) {
        return s.chars().allMatch(Character::isLetter);
    }

    // Reverse all alpha chars, then apply alternating caps
    private String buildConcatString(String alphaChars) {
        String reversed = new StringBuilder(alphaChars).reverse().toString();
        StringBuilder result = new StringBuilder();
        int capsIndex = 0; // tracks position among letters for casing
        for (char c : reversed.toCharArray()) {
            if (Character.isLetter(c)) {
                if (capsIndex % 2 == 0) result.append(Character.toUpperCase(c));
                else result.append(Character.toLowerCase(c));
                capsIndex++;
            }
        }
        return result.toString();
    }
}