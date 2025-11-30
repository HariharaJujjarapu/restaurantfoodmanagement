pipeline {
    agent any

    environment {
        KUBECONFIG = "/Users/harihara/.kube/config"
        DOCKER_IMAGE = "restaurantfoodmanagement_image"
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

                    echo "🐳 Running container..."
                    docker run -d \
                        --name restaurantfoodmanagement \
                        -p 8300:8300 \
                        ${DOCKER_IMAGE}:${BUILD_NUMBER}
                '''
            }
        }

        /* 4. DEPLOY TO KUBERNETES */
        stage('Deploy to Kubernetes') {
            steps {
                sh '''
                    sed -i '' "s|image: .*|image: ${DOCKER_IMAGE}:${BUILD_NUMBER}|g" deployment.yaml

                    kubectl apply -f namespace.yaml
                    kubectl apply -n ${K8S_NAMESPACE} -f deployment.yaml
                    kubectl apply -n ${K8S_NAMESPACE} -f service.yaml

                    kubectl rollout status deployment/restaurantfoodmanagement-deployment -n ${K8S_NAMESPACE}
                '''
            }
        }
    }
}
