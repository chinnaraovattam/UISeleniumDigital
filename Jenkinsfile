 node {
   stage ('Checkout')
   {   
	   git branch: 'master', credentialsId: '10d24e1d-6264-477f-be3f-f2e3d48c791d', url: 'https://source-team.asg.com/scm/cyp/qawebautomation.git'
   }
   
   // // Get the maven tool -- 'M3' maven tool must be configured in the global configuration.           
   def mvnHome = tool 'Maven35'
   
   stage('Build with Automation of testcases') {
   // Run the maven build test for auto build using POLL SCM H/5 * * * * - Testing No 1 In http://ustro764dev.asg.com   
   bat "${mvnHome}/bin/mvn -Dmaven.test.failure.ignore clean compile verify -f CypressWebAutomation"
   //step([$class: 'JUnitResultArchiver', testResults: '**/target/surefire-reports/TEST-*.xml'])
   }
   
   stage('Send-Email'){
	 echo "Before build Email to Specific developer(s)" 
	 mail bcc: '', body: 'Regression Test-Case  Reports are here http://ustro764dev:9000/cucumber-html-reports/', cc: '', from: '', replyTo: '', subject: 'New Automation Test Case Reports Generated', to: 'janakiraman.govindaswamy@asg.com,Remya.Vasu@asg.com'
	}
   
}
