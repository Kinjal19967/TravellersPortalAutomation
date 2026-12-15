pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maventest'
    }

    stages {
        stage('Run Tests') {
            steps {
                bat 'mvn clean test'
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'target/cucumber-report.html', allowEmptyArchive: true
        }
    }
}