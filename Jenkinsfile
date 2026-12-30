// Runs the tests on Jenkins: the practice API and its database first, then the scenarios.
// Needs a Linux agent with Docker and Docker Compose, and the Pipeline, Git, Docker Pipeline and HTML Publisher plugins.

pipeline {
  agent { label 'linux && docker' }

  parameters {
    choice(name: 'SUITE', choices: ['smoke', 'regression'], description: 'smoke: the most important scenarios. regression: all scenarios')
  }

  options {
    timeout(time: 30, unit: 'MINUTES')
    disableConcurrentBuilds()
    buildDiscarder(logRotator(numToKeepStr: '20'))
  }

  stages {
    stage('Start the API and the database') {
      steps {
        dir('qapractice-api') {
          git url: 'https://github.com/hakdogan1/qapractice-api.git', branch: 'main', changelog: false, poll: false
          sh 'docker compose up -d --build --wait'
        }
      }
    }

    stage('Tests') {
      agent {
        dockerfile {
          dir 'ci'
          reuseNode true
          // host: the tests find the API on 127.0.0.1, the same as on your computer
          args '--network=host --ipc=host'
        }
      }
      environment {
        // The temp folder stays between the builds, so Maven and Allure are downloaded only once
        HOME = "${env.WORKSPACE_TMP}"
        MAVEN_ARGS = "-B -ntp -Dmaven.repo.local=${env.WORKSPACE_TMP}/m2 -Dallure.install.directory=${env.WORKSPACE_TMP}/allure"
      }
      stages {
        stage('Compile') {
          steps { sh 'mvn clean test-compile' }
        }
        stage('Scenarios') {
          steps {
            script {
              def tag = params.SUITE == 'regression' ? '' : '-Dcucumber.filter.tags=@smoke'
              sh "mvn test -Dheadless=true -Dcucumber.execution.parallel.enabled=true ${tag}"
            }
          }
        }
      }
      post {
        always {
          // A problem with a report marks the build unstable. It never hides the result of the tests
          catchError(buildResult: 'UNSTABLE', stageResult: 'UNSTABLE') {
            sh 'mvn allure:report'
            publishHTML(target: [reportName: 'Cucumber Report', reportDir: 'target', reportFiles: 'cucumber-report.html', includes: 'cucumber-report.html', keepAll: true, alwaysLinkToLastBuild: true, allowMissing: false])
            publishHTML(target: [reportName: 'Allure Report', reportDir: 'target/site/allure-maven-plugin', reportFiles: 'index.html', keepAll: true, alwaysLinkToLastBuild: true, allowMissing: false])
          }
        }
      }
    }
  }

  post {
    // Every build starts with new demo data
    cleanup {
      sh 'docker compose -f qapractice-api/docker-compose.yml down --volumes || true'
      deleteDir()
    }
  }
}
