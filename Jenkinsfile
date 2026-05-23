pipeline {
    agent any

    environment {
        APP_NAME = 'product-catalog-api'
        APP_VERSION = '0.0.1-SNAPSHOT'
        JAR_FILE = "target/${APP_NAME}-${APP_VERSION}.jar"
        MAVEN_OPTS = '-Dfile.encoding=UTF-8'
    }

    parameters {
        booleanParam(name: 'DEPLOY', defaultValue: false, description: 'Build and start API + PostgreSQL via Docker Compose')
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'chmod +x mvnw'
                        sh './mvnw clean verify -B'
                    } else {
                        bat 'mvnw.cmd clean verify -B'
                    }
                }
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                script {
                    if (isUnix()) {
                        sh './mvnw -DskipTests package -B'
                    } else {
                        bat 'mvnw.cmd -DskipTests package -B'
                    }
                }
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: "${JAR_FILE}", fingerprint: true
            }
        }

        stage('Deploy (Docker)') {
            when {
                expression { return params.DEPLOY == true }
            }
            steps {
                script {
                    if (isUnix()) {
                        sh 'docker compose -f docker-compose.deploy.yml build'
                        sh 'docker compose -f docker-compose.deploy.yml up -d'
                    } else {
                        bat 'docker compose -f docker-compose.deploy.yml build'
                        bat 'docker compose -f docker-compose.deploy.yml up -d'
                    }
                }
            }
        }
    }

    post {
        success {
            echo "Pipeline succeeded. Artifact: ${JAR_FILE}"
        }
        failure {
            echo 'Pipeline failed. See stage logs above.'
        }
    }
}
