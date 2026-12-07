pipeline {
    agent any

    parameters {
        booleanParam(
            name: 'FORCAR_ERRO_COMPILACAO',
            defaultValue: false,
            description: 'Cenário 2: injeta um arquivo Java com erro de sintaxe para o build falhar'
        )
    }

    stages {
        stage('Preparar') {
            steps {
                // UID/GID do Jenkins para os containers gravarem arquivos com o mesmo dono
                sh '''
                    mkdir -p .m2
                    echo "JENKINS_UID=$(id -u)" > .env
                    echo "JENKINS_GID=$(id -g)" >> .env
                    docker --version
                    docker compose version
                '''
            }
        }

        stage('Injetar erro de compilacao') {
            when { expression { return params.FORCAR_ERRO_COMPILACAO } }
            steps {
                writeFile file: 'src/main/java/br/ufam/ci/Quebrado.java', text: '''package br.ufam.ci;

public class Quebrado {
    int valor = ;
}
'''
            }
        }

        stage('Build (container 1)') {
            steps {
                sh 'docker compose -f docker-compose.build.yml run --rm -T build'
            }
        }

        stage('Testes (container 2)') {
            steps {
                sh 'docker compose -f docker-compose.test.yml run --rm -T test'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
                }
            }
        }
    }

    post {
        success { echo 'Pipeline OK: build e testes passaram, cada um em seu container.' }
        failure { echo 'Pipeline falhou: veja o log da etapa que ficou vermelha.' }
        always {
            sh 'rm -f src/main/java/br/ufam/ci/Quebrado.java .env || true'
        }
    }
}
