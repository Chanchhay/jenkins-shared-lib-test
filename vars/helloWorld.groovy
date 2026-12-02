def call(){
  sh '''
    whoami
    echo "hello from shared libs"
    docker --version
    ansible --version
    java --version
    which jenkins
    which docker
    which ansible
    which nginx
  '''
}
