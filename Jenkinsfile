pipeline {
    agent any

    parameters {
        choice(
            name: 'TAG',
            choices: ['@regression', '@smoke', '@sanity'],
            description: 'Which tests to run'
        )
    }

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    stages {
        stage('Checkout') {
            steps {
                git url: 'https://github.com/Kinjal19967/travelers.git', branch: 'main'
            }
        }

        stage('Run Tests') {
            steps {
                bat "mvn clean test -Dcucumber.filter.tags=\"${params.TAG}\""
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'target/cucumber-report.html', allowEmptyArchive: true
        }
    }
}