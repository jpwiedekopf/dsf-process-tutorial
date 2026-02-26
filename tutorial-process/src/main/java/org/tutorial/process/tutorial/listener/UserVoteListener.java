package org.tutorial.process.tutorial.listener;

import dev.dsf.bpe.v2.ProcessPluginApi;
import dev.dsf.bpe.v2.activity.DefaultUserTaskListener;
import dev.dsf.bpe.v2.activity.values.CreateQuestionnaireResponseValues;
import dev.dsf.bpe.v2.variables.Variables;
import org.hl7.fhir.r4.model.QuestionnaireResponse;
import org.tutorial.process.tutorial.ConstantsTutorial;

import java.util.Optional;

public class UserVoteListener extends DefaultUserTaskListener {
    @Override
    protected void beforeQuestionnaireResponseCreate(ProcessPluginApi api, Variables variables, CreateQuestionnaireResponseValues createQuestionnaireResponseValues, QuestionnaireResponse beforeCreate) {
        Optional<String> firstInputParameter = api.getTaskHelper().getFirstInputParameterStringValue(variables.getStartTask(),
                ConstantsTutorial.CODESYSTEM_VOTING_PROCESS,
                ConstantsTutorial.CODESYSTEM_VOTING_PROCESS_VALUE_BINARY_QUESTION
        );
        Optional<QuestionnaireResponse.QuestionnaireResponseItemComponent> displayItem = firstInputParameter.map(p ->
                beforeCreate.getItem().stream().filter(i -> i.getLinkId().equals(ConstantsTutorial.CODESYSTEM_VOTING_PROCESS_VALUE_BINARY_QUESTION)).findFirst()
        ).orElseThrow();
        displayItem.ifPresent(q -> firstInputParameter.ifPresent(q::setText));
    }
}
