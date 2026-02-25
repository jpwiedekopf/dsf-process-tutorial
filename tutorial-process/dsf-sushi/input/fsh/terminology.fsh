RuleSet: TermMetadata(resourceType, profileType)
* ^meta.profile[+] = "http://dsf.dev/fhir/StructureDefinition/{profileType}"
* insert TagReadAll
* ^url = "http://example.org/fhir/{resourceType}/tutorial"
* ^version = "#{version}"
* ^status = #unknown
* ^publisher = "DSF Spring School"
* ^date = "1970-01-01"

CodeSystem: TutorialCs
Id: tutorial
Title: "Tutorial Task Input for DSF plugin dev tutorial"
Description: "A code system for the input of a task in the tutorial process."
* ^content = #complete
* insert TermMetadata(CodeSystem, code-system)
* ^caseSensitive = false
* #tutorial-input "Tutorial input parameter"

ValueSet: TutorialVs
Id: tutorial
Title: "ValueSet for Tutorial Task Input"
Description: "A value set that includes the codes for the tutorial task input."
* insert TermMetadata(ValueSet, value-set)
* ^status = #draft
* ^compose.include[+].system = "http://example.org/fhir/CodeSystem/tutorial"
* ^compose.include[=].version = "#{version}"