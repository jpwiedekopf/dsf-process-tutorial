package org.tutorial.process.tutorial;

import java.util.List;
import java.util.Map;

import org.tutorial.process.tutorial.spring.config.TutorialConfig;

import dev.dsf.bpe.v2.AbstractProcessPluginDefinition;

public class TutorialProcessPluginDefinition extends AbstractProcessPluginDefinition {
    @Override
    public List<String> getProcessModels() {
        return List.of("bpe/dic-process.bpmn", "bpe/cos-process.bpmn", "bpe/hrp-process.bpmn");
    }

    @Override
    public Map<String, List<String>> getFhirResourcesByProcessId() {

        String aDicProcess = "fhir/ActivityDefinition/dic-process.xml";
        String aCosProcess = "fhir/ActivityDefinition/cos-process.xml";
        String aHrpProcess = "fhir/ActivityDefinition/hrp-process.xml";
        String sTaskDicProcess = "fhir/StructureDefinition/task-start-dic-process.xml";
        String sTaskHelloCos = "fhir/StructureDefinition/task-hello-cos.xml";
        String sTaskHelloHrp = "fhir/StructureDefinition/task-hello-hrp.xml";
        String sTaskGoodbyeDic = "fhir/StructureDefinition/task-goodbye-dic.xml";
        String tTaskDraftStartDicProcess = "fhir/Task/task-dic-task.xml";
        String cTutorial = "fhir/CodeSystem/tutorial.xml";
        String vTutorial = "fhir/ValueSet/tutorial.xml";

        return Map.of(
                ConstantsTutorial.PROCESS_NAME_FULL_DIC,
                List.of(
                        aDicProcess,
                        sTaskDicProcess,
                        tTaskDraftStartDicProcess,
                        sTaskGoodbyeDic,
                        cTutorial,
                        vTutorial
                ),
                ConstantsTutorial.PROCESS_NAME_FULL_COS,
                List.of(
                        aCosProcess,
                        sTaskHelloCos,
                        cTutorial,
                        vTutorial
                ),
                ConstantsTutorial.PROCESS_NAME_FULL_HRP,
                List.of(
                        aHrpProcess,
                        cTutorial,
                        sTaskHelloHrp,
                        vTutorial
                )
        );
    }

    @Override
    public List<Class<?>> getSpringConfigurations() {
        return List.of(TutorialConfig.class);
    }
}
