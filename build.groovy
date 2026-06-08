import groovy.json.JsonSlurper
import hudson.util.Secret

pipeline {
	agent any

	options {
		skipStagesAfterUnstable()
	}
	
	environment {
        JAVA_HOME = tool 'JDK17'
       }


	stages {
		stage('Build') {
			steps {
				sh 'mvn -B -DskipTests clean package'
			}

			post {
				always {
					archiveArtifacts artifacts: 'packaging/target/*.tar', fingerprint: true
				}
			}
		}

		stage('Deploy to Artifactory') {
			steps {
				script {
					def server = Artifactory.server 'artifactory-server-id'
					def buildInfo = Artifactory.newBuildInfo()

					def files = findFiles(glob: 'packaging/target/*.tar')
					def targetDir = 'com/sarvatra/jenkins/microservicetemplate'
					def repo = 'libs-release-local'
					def baseUrl = server.getUrl()
					files.each { file ->
						def fileName = file.getName()
						def targetPath = "${repo}/${targetDir}/${fileName}"
						echo "Target Path ${targetPath}"

						def fileExists = sh(
							script: "curl -s --head '${baseUrl}/${targetPath}' | grep -q '200 OK'",
							returnStatus: true
						)
						
						if (fileExists == 0) {
							echo "${fileName} already exists in Artifactory. Skipping upload."
							error("${fileName} already exists in Artifactory. Skipping upload.")
						} else {
							
							def uploadSpec = """{
								"files": [
											{
												"pattern": "${file.path}",
												"target": "${targetPath}"
									  		}
										]
									}"""
				
							
							server.upload(uploadSpec,buildInfo)
							currentBuild.description = "${baseUrl}/${targetPath}"
							return;
						}
					}
				}
			}
		}
	}

}
