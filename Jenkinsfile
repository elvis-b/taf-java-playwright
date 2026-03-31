pipeline {
  agent any

  triggers {
    // Poll SCM every 2 minutes for changes (H/2 means every 2 minutes with hash distribution)
    pollSCM('H/2 * * * *')
  }

  environment {
    MAVEN_OPTS             = '-Xmx1024m'
    SPRING_PROFILES_ACTIVE = 'qa'
  }

  stages {
    stage('Checkout') {
      steps {
        checkout scm
        sh 'git rev-parse --short HEAD'
      }
    }

    stage('Build') {
      steps {
        sh 'mvn -q -DskipTests=true clean install'
      }
    }

    stage('API Tests') {
      steps {
        sh 'mvn -q -pl api-tests -am test'
      }
    }

    stage('UI Tests') {
      steps {
        sh 'mvn -q -pl ui-tests -am test -Dspring.profiles.active=qa'
      }
    }

    stage('Reports') {
      steps {
        sh '''
          mkdir -p target/allure-results || true
        '''
        archiveArtifacts artifacts: 'target/**', allowEmptyArchive: true
      }
    }
  }

  post {
    always {
      junit 'api-tests/target/cucumber-reports/*.xml'
      junit 'ui-tests/target/cucumber-reports/*.xml'
    }
  }
}