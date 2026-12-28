package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

import java.util.Locale;
import java.util.regex.Pattern;

public record WalletAddress(String value) {

    private static final Pattern ADDRESS_PATTERN = Pattern.compile("^0x[0-9a-fA-F]{40}$");

    public WalletAddress{
        if (value == null){
            throw new InvalidDomainException("Wallet address cannot be null");
        }
        if (!ADDRESS_PATTERN.matcher(value).matches()){
            throw new InvalidDomainException("Invalid address format");
        }
        value = value.toLowerCase(Locale.ROOT);
    }





}
