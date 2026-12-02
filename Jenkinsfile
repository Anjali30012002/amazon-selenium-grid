pipeline {
    agent any
    stages {
        stage('Start Selenium Grid') {
            steps {
                sh 'docker compose up -d'
                sh 'sleep 25'
            }
        }
        stage('Run Cross-Browser Tests') {
            steps {
                sh 'mvn clean test'
            }
        }
    }
    post {
        always {
            junit '**/target/surefire-reports/junitreports/*.xml'
            sh 'docker compose down'
        }
    }
}
