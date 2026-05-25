def call(String goal) {
    echo "--- Shared Library: Running Maven with goal: ${goal} ---"
    sh "mvn ${goal}"
}
