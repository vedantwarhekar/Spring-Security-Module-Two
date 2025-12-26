package com.secritytwo.springsecurity.cache;

import com.secritytwo.springsecurity.entity.ConfigJournalAppEntity;
import com.secritytwo.springsecurity.repository.ConfigJournalAppRepository;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class AppCache {

    @Autowired
    private ConfigJournalAppRepository configJournalAppRepository;

    public Map<String,String> appCache;

    @PostConstruct
    public void init(){
        log.info("Initializing App Cache...");

        appCache = new HashMap<>();
        List<ConfigJournalAppEntity> all = configJournalAppRepository.findAll();

        log.info("Total Records Found: {}", all.size());

        for (ConfigJournalAppEntity configJournalAppEntity : all) {
            log.info("Loaded: key={} value={}",
                    configJournalAppEntity.getKey(),
                    configJournalAppEntity.getValue());
            appCache.put(configJournalAppEntity.getKey(), configJournalAppEntity.getValue());
        }

        log.info("gen_api value = {}", appCache.get("gen_api"));
        log.info("Cache loading done.");
    }
}
