.PHONY: build fsh all

all: fsh xml

fsh: sushi
sushi: input/fsh/*
	sushi build -o .

xml:
	for file in fsh-generated/resources/*.json; do \
		resourceType=$$(basename $$file | cut -d'-' -f1); \
		echo $$resourceType; \
		json_without_id="fsh-generated/resources/$$(basename $$file).without-id.json"; \
		jq 'del(.id)' $$file > $$json_without_id; \
		base_json_name="$$(basename $$file .json | cut -d'-' -f2-)"; \
		echo "Processing $$file with base name $$base_json_name"; \
		xml_file=../src/main/resources/fhir/$$resourceType/$$base_json_name.xml; \
		fhir push $$json_without_id; \
		fhir save $$xml_file --xml --pretty; \
		sed 's/<date value="1970-01-01" \/>/<date value="#{date}" \/>/g' $$xml_file > tmp.xml && mv tmp.xml $$xml_file; \
	done