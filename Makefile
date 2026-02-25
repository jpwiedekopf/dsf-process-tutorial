.PHONY: verify lint clean docker

VERSION = 1.1.0.0
EXERCISE = 2
LINTER = "./linter-cli-0.1.2.jar"
DOCKER_COMPOSE = "./dev-setup/docker-compose.yml"
DOCKER_SERVICES = dic-fhir dic-bpe

clean:
	cd tutorial-process
	mvn clean

verify:
	cd tutorial-process
	mvn clean install -Pexercise-$(EXERCISE)

lint: verify
	java -jar $(LINTER) -p ./tutorial-process/target/tutorial-process-$(VERSION)-SNAPSHOT.jar

docker:
	docker compose -f $(DOCKER_COMPOSE) restart $(DOCKER_SERVICES)

all: lint docker