pipeline {
    agent any

    parameters {
        choice(name: 'BROWSER', choices: ['edge', 'chrome'], description: 'Target browser')
        string(name: 'GROUPS', defaultValue: '', description: 'Optional TestNG groups (e.g. smoke, regression, api)')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Test') {
            steps {
                script {
                    def browser = params.BROWSER ?: 'edge'
                    def groupArg = params.GROUPS?.trim() ? "-Dgroups=${params.GROUPS.trim()}" : ""
                    sh "mvn clean test -Dbrowser=${browser} -Dheadless=true ${groupArg}"
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'reports/ExtentReport.html', allowEmptyArchive: true
        }
    }
}
