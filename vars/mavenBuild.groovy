def call(String goals = 'clean install -DskipTests') {
    sh "mvn ${goals}"
}