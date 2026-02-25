RuleSet: ProfileMetadata
* insert TagReadAll
* ^meta.profile[+] = "http://dsf.dev/fhir/StructureDefinition/structure-definition"
* ^version = "#{version}" // managed by BPE
* ^status = #unknown // managed by BPE
* ^experimental = false
* ^date = "1970-01-01" // managed by BPE, overriden in makefile
* ^fhirVersion = #4.0.1
* ^kind = #resource
* ^abstract = false
* ^derivation = #constraint

RuleSet: ExtensionExplicitType(valueString)
* ^extension[+].url = $hl7-explicit-type-name
* ^extension[=].valueString = "{valueString}"

RuleSet: instantiatesCanonical(processId)
* instantiatesCanonical = "http://example.org/bpe/Process/{processId}|#{version}" (exactly)

Profile: HelloCos
Parent: $dsf-task
Id: task-hello-cos
Title: "Hello COS"
Description: "A simple structure definition for the tutorial process."
* insert ProfileMetadata
* insert instantiatesCanonical(cosProcess)
* input 2..3
  * insert ExtensionExplicitType(Parameter)
* input[message-name]
  * insert ExtensionExplicitType(Parameter)
* input[message-name].value[x] only string
  * ^fixedString = "helloCos"
* input[business-key] 0..1
  * insert ExtensionExplicitType(Parameter)
* input[correlation-key] 0..0
  * insert ExtensionExplicitType(Parameter)