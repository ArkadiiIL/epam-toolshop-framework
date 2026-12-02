pipeline {
    agent any

    tools {
        jdk 'jdk-21'
        maven 'maven-3'
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser to run tests in')
        choice(name: 'ENVIRONMENT', choices: ['dev', 'qa'], description: 'Test data environment')
        choice(name: 'SUITE', choices: ['regression', 'smoke'], description: 'TestNG suite')
    }

    stages {
        stage('Test') {
            steps {
                bat "mvn clean test -Dbrowser=${params.BROWSER} -Denvironment=${params.ENVIRONMENT} -Dsuite=${params.SUITE} -Dmaven.test.failure.ignore=true"
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/TEST-*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'target/screenshots/*.png, logs/*.log', allowEmptyArchive: true
        }
    }
}