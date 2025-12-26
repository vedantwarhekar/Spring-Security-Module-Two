package com.secritytwo.springsecurity.service;

import com.secritytwo.springsecurity.entity.User;
import com.secritytwo.springsecurity.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void addTest(){
        assertEquals(4,2+2);
    }


//    @Disabled
//    @ParameterizedTest
//    @CsvSource({
//            "1,1,2",
//            "2,3,5",
//            "4,5,7"
//    })
//    public void test(int a, int b, int excepted){
//        assertEquals(excepted,a+b);
//    }

//    @Test
//    public void testFindByUserName(){
//        assertNotNull(userRepository.findByUserName("nayan"));
//        User user = userRepository.findByUserName("nayan");
//        assertTrue(!user.getJournalEntries().isEmpty());
//    }

//    @ParameterizedTest
//    @CsvSource({
//            "nayan",
//            "manav",
//            "vedant"
//    })
//    public void testFindByUserName(String name){
//        assertNotNull(userRepository.findByUserName(name),"Failed for"+ name);
//        User user = userRepository.findByUserName(name);
//        assertTrue(!user.getJournalEntries().isEmpty());
//    }

//    @ParameterizedTest
//    @ValueSource(strings = {
//            "nayan",
//            "manav",
//            "vedant"
//    })
//    public void testFindByUserName(String name){
//        assertNotNull(userRepository.findByUserName(name));
//    }
    @ParameterizedTest
    @ArgumentsSource(UserArgumentProvider.class)
    public void testCreateUser(User user){
        assertNotNull(userService.saveNewUser(user));
    }

    // Lether method of JUnit Testing through Chatgpt
}
