package org.tutorial.process.tutorial.service;

import dev.dsf.bpe.v2.ProcessPluginApi;
import dev.dsf.bpe.v2.activity.ServiceTask;
import dev.dsf.bpe.v2.error.ErrorBoundaryEvent;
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

        Optional<Task.ParameterComponent> firstInputParameter = api.getTaskHelper().getFirstInputParameter(variables.getStartTask(), CODESYSTEM_TUTORIAL, CODESYSTEM_TUTORIAL_VALUE_TUTORIAL_INPUT, StringType.class);
        firstInputParameter.ifPresentOrElse(parameterComponent -> {
            StringType value = (StringType) parameterComponent.getValue();
            logger.info("Received input parameter with value {}", value.getValue());
        }, () -> logger.warn("Started task with no input parameter"));

    }
}
