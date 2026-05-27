package com.xxl.job.admin.core.conf;

import org.mybatis.spring.SqlSessionTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Map;

@Component
public class MybatisPlusMonit {
    private static Logger logger = LoggerFactory.getLogger(MybatisPlusMonit.class);
    @Autowired
    private Map<String, SqlSessionTemplate> sqlSessionTemplates;
    ;

    @PostConstruct
    public void init() {
        sqlSessionTemplates.forEach((name, sqlSessionTemplate) -> {
            org.apache.ibatis.session.Configuration configuration = sqlSessionTemplate.getConfiguration();
            logger.info("mybatis-plus {} {} : {}", name, "localCacheScope", configuration.getLocalCacheScope());
        });

    }
}
