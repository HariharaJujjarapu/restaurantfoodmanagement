pipeline {
    agent any

    environment {
        KUBECONFIG = "/Users/harihara/.kube/config"
        DOCKER_IMAGE = "restaurantfoodmanagement_image"
        DOCKER_REGISTRY = "" // set to registry URL (eg. my-registry.io/myteam) if you want to push
        K8S_NAMESPACE = "restaurantfoodmanagement"
    }

    stages {

        /* 1. CHECKOUT */
        stage('Checkout') {
            steps {
                git branch: 'main', 
                    url: 'https://github.com/HariharaJujjarapu/restaurantfoodmanagement'
            }
        }

        /* 2. BUILD DOCKER IMAGE */
        stage('Build') {
            steps {
                sh '''
                    echo "🚀 Building Docker image..."
                    docker build -t ${DOCKER_IMAGE}:${BUILD_NUMBER} -f Dockerfile .

                    # If DOCKER_REGISTRY is set, tag and push to registry so remote K8s can pull
                    if [ -n "${DOCKER_REGISTRY}" ]; then
                      echo "📤 Tagging and pushing image to registry: ${DOCKER_REGISTRY}"
                      docker tag ${DOCKER_IMAGE}:${BUILD_NUMBER} ${DOCKER_REGISTRY}/${DOCKER_IMAGE}:${BUILD_NUMBER}
                      docker push ${DOCKER_REGISTRY}/${DOCKER_IMAGE}:${BUILD_NUMBER}
                    fi
                '''
            }
        }

        /* 3. RUN DOCKER LOCALLY (No DB!) */
        stage('Run Container') {
            steps {
                sh '''
                    echo "🧹 Cleaning old container..."

                    if [ "$(docker ps -aq -f name=restaurantfoodmanagement)" ]; then
                        docker stop restaurantfoodmanagement || true
                        docker rm -f restaurantfoodmanagement || true
                    fi

                    echo "🐳 Running container with profile no-db..."
                    docker run -d \
                        --name restaurantfoodmanagement \
                        -p 8300:8300 \
                        -e SPRING_PROFILES_ACTIVE=no-db \
                        ${DOCKER_IMAGE}:${BUILD_NUMBER}

                    # simple health check (tries for up to ~30s)
                    i=0
                    until curl -sSf http://localhost:8300/rfms/findAll >/dev/null 2>&1 || [ $i -ge 6 ]; do
                      echo "Waiting for app to start... ($i)"
                      sleep 5
                      i=$((i+1))
                    done
                    if [ $i -ge 6 ]; then
                      echo "ERROR: application did not start in time"
                      docker logs restaurantfoodmanagement || true
                      exit 1
                    fi
                    echo "App started (no-db)"
                '''
            }
        }

        /* 4. DEPLOY TO KUBERNETES */
        stage('Deploy to Kubernetes') {
            steps {
                sh '''
                    # decide which image to use (possibly pushed to registry)
                    IMAGE=${DOCKER_IMAGE}:${BUILD_NUMBER}
                    if [ -n "${DOCKER_REGISTRY}" ]; then
                      IMAGE=${DOCKER_REGISTRY}/${DOCKER_IMAGE}:${BUILD_NUMBER}
                    fi

                    kubectl apply -f namespace.yaml || true
                    kubectl apply -n ${K8S_NAMESPACE} -f deployment.yaml
                    kubectl apply -n ${K8S_NAMESPACE} -f service.yaml

                    # Update deployment image in a portable way and set no-db profile
                    kubectl set image deployment/restaurantfoodmanagement-deployment restaurantfoodmanagement-container=${IMAGE} -n ${K8S_NAMESPACE}
                    kubectl set env deployment/restaurantfoodmanagement-deployment SPRING_PROFILES_ACTIVE=no-db -n ${K8S_NAMESPACE}

                    kubectl rollout status deployment/restaurantfoodmanagement-deployment -n ${K8S_NAMESPACE} --timeout=120s
                '''
            }
        }
    }
}
