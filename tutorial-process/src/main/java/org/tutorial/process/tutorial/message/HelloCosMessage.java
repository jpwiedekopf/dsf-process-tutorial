package org.tutorial.process.tutorial.message;

import dev.dsf.bpe.v2.ProcessPluginApi;
import dev.dsf.bpe.v2.activity.MessageEndEvent;
import dev.dsf.bpe.v2.activity.MessageIntermediateThrowEvent;
import dev.dsf.bpe.v2.activity.values.SendTaskValues;
import dev.dsf.bpe.v2.variables.Target;
import dev.dsf.bpe.v2.variables.Variables;
import org.hl7.fhir.r4.model.Coding;
import org.hl7.fhir.r4.model.StringType;
import org.hl7.fhir.r4.model.Task;
import org.tutorial.process.tutorial.ConstantsTutorial;

import java.util.List;
import java.util.Optional;

// Only needed for exercise 4 and above
public class HelloCosMessage implements MessageIntermediateThrowEvent {
    @Override
    public List<Task.ParameterComponent> getAdditionalInputParameters(ProcessPluginApi api, Variables variables, SendTaskValues sendTaskValues, Target target) {

        Optional<String> inputParam = api.getTaskHelper().getFirstInputParameterStringValue(variables.getStartTask(), ConstantsTutorial.CODESYSTEM_TUTORIAL, ConstantsTutorial.CODESYSTEM_TUTORIAL_VALUE_TUTORIAL_INPUT);

        String resourceVersion = api.getProcessPluginDefinition().getResourceVersion();

        return inputParam.map((param) -> List.of(api.getTaskHelper().createInput(new StringType().setValue(param), ConstantsTutorial.CODESYSTEM_TUTORIAL, ConstantsTutorial.CODESYSTEM_TUTORIAL_VALUE_TUTORIAL_INPUT, resourceVersion))).orElse(List.of());
    }
}
