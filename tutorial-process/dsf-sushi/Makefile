.PHONY: build fsh all

fsh: sushi
sushi: input/fsh/*
	sushi build -o .

xml:
	for file in fsh-generated/resources/*.json; do \
		resourceType=$$(basename $$file | cut -d'-' -f1); \
		json_without_id="fsh-generated/resources/$$(basename $$file).without-id.json"; \
		jq 'del(.id)' $$file > $$json_without_id; \
		xml_file=../src/main/resources/fhir/$$resourceType/tutorial.xml; \
		fhir push $$json_without_id; \
		fhir save $$xml_file --xml --pretty; \
		sed 's/<date value="1970-01-01" \/>/<date value="#{date}" \/>/g' $$xml_file > tmp.xml && mv tmp.xml $$xml_file; \
	done

all: fsh xml