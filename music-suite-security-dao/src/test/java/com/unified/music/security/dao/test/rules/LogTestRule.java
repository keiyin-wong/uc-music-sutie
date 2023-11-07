package com.unified.music.security.dao.test.rules;

import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogTestRule implements TestRule {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Statement apply(Statement statement, Description description) {

        return new Statement() {
            @Override
            public void evaluate() throws Throwable {

                logger.info("-----------------------------");

                logger.info("Test class name: "+description.getClassName());
                logger.info("Test method name: "+description.getMethodName());

                statement.evaluate();


                logger.info("-----------------------------");
            }
        };
    }
}
