def call(String bucket, String region, String credentialsId) {
    withCredentials([[$class: 'AmazonWebServicesCredentialsBinding',
                      credentialsId: credentialsId]]) {
        sh """
            JAR_FILE=\$(ls target/*.jar | head -n 1)
            if [ -f "\$JAR_FILE" ]; then
              echo "Uploading \$JAR_FILE to S3 bucket ${bucket}..."
              aws s3 cp \$JAR_FILE s3://${bucket}/ --region ${region}
            else
              echo "No JAR file found!"
              exit 1
            fi
        """
    }
}
