include ../../infra/hadolint/hadolint.mk
SSM_CHAINCODE_DOCKERFILE 	:= Dockerfile
SSM_CHAINCODE_NAME 			:= c2-chaincode-ssm
SSM_CHAINCODE_IMG 			:= ${SSM_CHAINCODE_NAME}:${VERSION}

.PHONY: lint build test publish promote

test:
	echo 'No Lint'

# chaincode-ssm
lint:
	docker run --rm -i ${HADOLINT_IMAGE} < Dockerfile

build:
	docker buildx build --output type=docker,compression=gzip,force-compression=true \
		--platform=linux/amd64 \
		--no-cache \
		--build-arg VERSION=${VERSION} \
		-f ${SSM_CHAINCODE_DOCKERFILE} \
		-t ${SSM_CHAINCODE_IMG} .

push:
	@bash ../../infra/docker-push.sh ${SSM_CHAINCODE_IMG} ${DOCKER_REPOSITORY}${SSM_CHAINCODE_IMG}

inspect:
	@docker run -it ${SSM_CHAINCODE_IMG} sh
