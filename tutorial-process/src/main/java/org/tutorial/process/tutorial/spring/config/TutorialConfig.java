package org.tutorial.process.tutorial.spring.config;

import dev.dsf.bpe.v2.documentation.ProcessDocumentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.dsf.bpe.v2.spring.ActivityPrototypeBeanCreator;
import org.springframework.context.annotation.Scope;
import org.tutorial.process.tutorial.message.GoodbyeDicMessage;
import org.tutorial.process.tutorial.message.HelloCosMessage;
import org.tutorial.process.tutorial.message.HelloHrpMessage;
import org.tutorial.process.tutorial.service.CosTask;
import org.tutorial.process.tutorial.service.DicTask;
import org.tutorial.process.tutorial.service.HrpTask;

@Configuration
public class TutorialConfig {

    /**
     * the bean must be registered as a prototype because of Hauke doing Hauke things, per Simon
     *
     * @return the bean
     */
    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public DicTask dicTask() {
        return new DicTask(enableLogging);
    }

    @Value("${example.org.enableLogging:false}")
    @ProcessDocumentation(description = "Enables additional logging of the dic process", processNames = {"dicProcess"})
    private boolean enableLogging;


    /**
     * classes registered here are automatically registered as prototype beans, reducing a lot of boilerplate
     * @return Creator that registers referenced classes as prototype beans
     */
    @Bean
    public static ActivityPrototypeBeanCreator activityPrototypeBeanCreator() {
        return new ActivityPrototypeBeanCreator(
                HelloCosMessage.class,
                HelloHrpMessage.class,
                GoodbyeDicMessage.class,
                CosTask.class,
                HrpTask.class);
    }

}
