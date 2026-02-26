package org.tutorial.process.tutorial.service;

import dev.dsf.bpe.v2.ProcessPluginApi;
import dev.dsf.bpe.v2.activity.ServiceTask;
import dev.dsf.bpe.v2.error.ErrorBoundaryEvent;
import dev.dsf.bpe.v2.variables.Target;
import dev.dsf.bpe.v2.variables.Variables;
import org.hl7.fhir.r4.model.Coding;
import org.hl7.fhir.r4.model.StringType;
import org.hl7.fhir.r4.model.Task;
import org.hl7.fhir.r4.model.Type;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

import static org.tutorial.process.tutorial.ConstantsTutorial.CODESYSTEM_TUTORIAL;
import static org.tutorial.process.tutorial.ConstantsTutorial.CODESYSTEM_TUTORIAL_VALUE_TUTORIAL_INPUT;

public class DicTask implements ServiceTask {

    private final Logger logger = LoggerFactory.getLogger(DicTask.class);
    private final boolean enableLogging;

    public DicTask(boolean enableLogging) {
        this.enableLogging = enableLogging;
    }

    @Override
    public void execute(ProcessPluginApi api, Variables variables) throws ErrorBoundaryEvent, Exception {
        if (this.enableLogging) {
            variables.getStartTask().getRestriction().getRecipient().forEach(reference -> logger.info("Received a task {} for recipient {} in namespace {}", variables.getStartTask().getId(), reference.getIdentifier().getValue(), reference.getIdentifier().getSystem()));
        }

        Optional<String> firstInputParameter = api.getTaskHelper().getFirstInputParameterStringValue(variables.getStartTask(), CODESYSTEM_TUTORIAL, CODESYSTEM_TUTORIAL_VALUE_TUTORIAL_INPUT);

        firstInputParameter.ifPresentOrElse(value -> {
            logger.info("Received input parameter with value {}", value);
            //noinspection unused - changed in ex6
            boolean sendMessage = false;
            try {
                if (Integer.parseInt(value) == 42) {
                    //noinspection UnusedAssignment - changed in ex6
                    sendMessage = true;
                    logger.info("Sending message");
                } else {
                    logger.info("Not sending message, not the answer: {}", value);
                }
            } catch (NumberFormatException e) {
                logger.info("Not sending message, not a number: {}", value);
            }
            //variables.setBoolean("sendMessage", sendMessage);
            variables.setBoolean("sendMessage", true);
        }, () -> logger.error("No input parameter found"));

        Target target = variables.createTarget("cos.dsf.test", "cos.dsf.test_Endpoint", "https://cos/fhir");
        variables.setTarget(target);


    }
}
