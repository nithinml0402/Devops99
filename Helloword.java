pipeline {
    agent any

    stages {

        stage('Build') {
            steps {
                bat 'javac HelloWord.java'
            }
        }

        stage('Test') {
            steps {
                bat 'java HelloWord'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: '*.class', fingerprint: true
            }
        }
    }
}
