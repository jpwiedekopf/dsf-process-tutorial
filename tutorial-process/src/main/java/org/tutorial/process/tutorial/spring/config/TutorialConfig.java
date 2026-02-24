package org.tutorial.process.tutorial.spring.config;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.dsf.bpe.v2.spring.ActivityPrototypeBeanCreator;
import org.springframework.context.annotation.Scope;
import org.tutorial.process.tutorial.service.DicTask;

@Configuration
public class TutorialConfig {

    /**
     * the bean must be registered as a prototype because of Hauke doing Hauke things, per Simon
     *
     * @return the bean
     */
    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public static DicTask dicTask() {
        return new DicTask();
    }

    @Bean
    public static ActivityPrototypeBeanCreator activityPrototypeBeanCreator() {
        return new ActivityPrototypeBeanCreator();
    }

}
