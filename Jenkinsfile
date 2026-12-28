pipeline {
  agent any
  parameters {
    choice(name: 'SUITE', choices: ['testng.xml', 'testng-smoke.xml', 'testng-parallel.xml'], description: 'TestNG suite')
    choice(name: 'BROWSER', choices: ['chrome', 'edge'], description: 'Browser')
    booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run browser headless')
  }
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Build') { steps { bat 'mvn clean test-compile' } }
    stage('Test') { steps { bat 'mvn test "-DsuiteXmlFile=%SUITE%" "-Dbrowser=%BROWSER%" "-Dheadless=%HEADLESS%"' } }
    stage('Report') { steps { echo 'Allure results are collected in allure-results' } }
  }
  post { always { allure includeProperties: false, jdk: '', results: [[path: 'target/allure-results']] } }
}
