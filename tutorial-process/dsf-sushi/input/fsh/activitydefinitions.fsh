RuleSet: authorizeProcessBase(messageName, taskProfile)
* extension[+]
  * url = $dsf-ext-process-authorization
  * extension[+]
    * url = "message-name"
    * valueString = "{messageName}"
  * extension[+]
    * url = "task-profile"
    * valueCanonical = "{taskProfile}|#{version}"

RuleSet: authorizeProcessForOrganization(authorizeForUrl, role, organizationId)
* extension[=]
  * extension[+]
    * url = "{authorizeForUrl}"
    * valueCoding = $dsf-cs-process-authorization#{role}
      * extension[+].url = $dsf-ext-process-authorization-organization
      * extension[=].valueIdentifier.system = $dsf-sid-organization
      * extension[=].valueIdentifier.value = "{organizationId}"

RuleSet: authorizeProcessForPractitionerRole(authorizeForUrl, role, practitionerRole)
* extension[=]
  * extension[+]
    * url = "{authorizeForUrl}"
    * valueCoding = $dsf-cs-process-authorization#{role}
      * extension[+].url = $dsf-ext-process-authorization-practitioner-role
      * extension[=].valueIdentifier[+].system = $dsf-cs-practitioner-role
      * extension[=].valueIdentifier[=].value = "{practitionerRole}"


Instance: cos-process
InstanceOf: ActivityDefinition
Usage: #definition
* meta.profile[+] = $dsf-activity-definition
* insert TagReadAllNoCaret
* insert authorizeProcessBase(helloCos, http://example.org/fhir/StructureDefinition/task-hello-cos)
* insert authorizeProcessForOrganization(requester, REMOTE_ORGANIZATION, dic.dsf.test)
* insert authorizeProcessForOrganization(recipient, LOCAL_ORGANIZATION, cos.dsf.test)
* status = #unknown //managed by BPE
* version = "#{version}" //managed by BPE
* kind = #Task
* experimental = false
* date = "1970-01-01" //managed by BPE, overridden in makefile
* url = "http://example.org/bpe/Process/cosProcess"
* name = "CosProcess"
* title = "Cos Process"