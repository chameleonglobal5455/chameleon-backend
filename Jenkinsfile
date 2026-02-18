pipeline {
    agent any

    tools {
        maven 'MAVEN'
        jdk 'JDK23'
    }

    environment {
        REGISTRY = "docker.io"
        DOCKER_NAMESPACE = "alealetha"
        REPOSITORY = "chameleonset"  // único repositório para todas as imagens
        MICROSERVICES = '''
            booking
            cache-event
            controller
            discovery
            financial
            gateway
            int-downtown
            int-oneclicket
            int-travelconnection
            int-victorylive
            paymentgateway
            searchengine
        '''
    }

    stages {
        stage('Checkout') {
            steps {
                git(
                    branch: 'developer',
                    credentialsId: 'felipe',
                    url: 'https://felipe_chameleon@bitbucket.org/chameleonglobal/chameleonsethub.git'
                )
            }
        }

        stage('Build Maven') {
            steps {
                script {
                    MICROSERVICES.trim().split('\n').each { svc ->
                        def service = "chameleonset-" + svc.trim()
                        if (svc.trim()) {
                            dir(service) {
                                sh 'mvn clean install -DskipTests'
                            }
                        }
                    }
                }
            }
        }

        stage('Docker Login') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        echo "${DOCKER_PASS}" | docker login -u "${DOCKER_USER}" --password-stdin
                    '''
                }
            }
        }

        stage('Build, Tag and Push Docker Images') {
            steps {
                script {
                    MICROSERVICES.trim().split('\n').each { svc ->
                        def service = "chameleonset-" + svc.trim()
                        if (svc.trim()) {
                            def tagName = "${REGISTRY}/${DOCKER_NAMESPACE}/${REPOSITORY}:chameleonset-${svc.trim()}"
                            dir(service) {
                                sh """
                                    docker build -f Dockerfilesandbox -t ${service}:latest .
                                    docker tag ${service}:latest ${tagName}
                                    docker push ${tagName}
                                """
                            }
                        }
                    }
                }
            }
        }
    }
}
