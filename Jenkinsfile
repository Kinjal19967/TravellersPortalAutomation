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