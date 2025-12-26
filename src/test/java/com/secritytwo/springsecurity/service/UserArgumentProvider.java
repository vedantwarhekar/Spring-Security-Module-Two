package com.secritytwo.springsecurity.service;

import com.secritytwo.springsecurity.entity.User;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class UserArgumentProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext) throws Exception
    {
        return Stream.of(
               Arguments.of(User.builder().userName("vedant").password("1234").build()),
                Arguments.of(User.builder().userName("suraj").password("1234").build())
        );
    }
}
