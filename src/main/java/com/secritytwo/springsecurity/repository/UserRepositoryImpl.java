package com.secritytwo.springsecurity.repository;

import com.secritytwo.springsecurity.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

public class UserRepositoryImpl {

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> getUserForSa(){
        Query query = new Query();
        query.addCriteria(Criteria.where("email").regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$\n"));
        query.addCriteria(Criteria.where("sentimentAnalysis").is(true));
        query.addCriteria(Criteria.where("roles").in("ADMIN","USER"));
        List<User> users = mongoTemplate.find(query,User.class);
        return users;
    }
}
