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
        script {
          // Run tests but don't fail the build if tests fail
          def apiTestResult = sh(script: 'mvn -q -pl api-tests -am test', returnStatus: true)
          if (apiTestResult != 0) {
            echo "⚠️ API tests had failures (Exit code: ${apiTestResult})"
            currentBuild.result = 'UNSTABLE'
          }
        }
      }
    }

    stage('UI Tests') {
      steps {
        script {
          // Run tests but don't fail the build if tests fail
          def uiTestResult = sh(script: 'mvn -q -pl ui-tests -am test -Dspring.profiles.active=qa', returnStatus: true)
          if (uiTestResult != 0) {
            echo "⚠️ UI tests had failures (Exit code: ${uiTestResult})"
            currentBuild.result = 'UNSTABLE'
          }
        }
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
      script {
        // Publish test results if they exist
        try {
          junit allowEmptyResults: true, testResults: 'api-tests/target/cucumber-reports/*.xml'
        } catch (Exception e) {
          echo "⚠️ No API test results found: ${e.message}"
        }

        try {
          junit allowEmptyResults: true, testResults: 'ui-tests/target/cucumber-reports/*.xml'
        } catch (Exception e) {
          echo "⚠️ No UI test results found: ${e.message}"
        }
      }
    }
  }
}