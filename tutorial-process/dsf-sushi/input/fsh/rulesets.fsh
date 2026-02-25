RuleSet: TagReadAll
* ^meta.tag[+].system = "http://dsf.dev/fhir/CodeSystem/read-access-tag"
* ^meta.tag[=].code = #ALL

RuleSet: TagReadAllNoCaret
* meta.tag[+].system = "http://dsf.dev/fhir/CodeSystem/read-access-tag"
* meta.tag[=].code = #ALL