package org.tutorial.process.tutorial.service;

import dev.dsf.bpe.v2.ProcessPluginApi;
import dev.dsf.bpe.v2.activity.ServiceTask;
import dev.dsf.bpe.v2.error.ErrorBoundaryEvent;
import dev.dsf.bpe.v2.variables.Variables;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DicTask implements ServiceTask {

    private final Logger logger = LoggerFactory.getLogger(DicTask.class);

    @Override
    public void execute(ProcessPluginApi api, Variables variables) throws ErrorBoundaryEvent, Exception {
        variables.getStartTask().getRestriction().getRecipient().forEach(reference -> logger.info("Received a task {} for recipient {} in namespace {}",
                variables.getStartTask().getId(),
                reference.getIdentifier().getValue(),
                reference.getIdentifier().getSystem()
        ));
    }
}
