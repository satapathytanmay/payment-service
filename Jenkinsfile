@Library('company-ci-library') _

buildAndDeploy(
    appName: 'payment-service',
    ecrRepository: 'payment-service',

    gitOpsRepo: 'https://github.com/satapathytanmay/retail-gitops.git',
    gitOpsBranch: 'main',
    gitOpsCredentialsId: 'github-gitops-credentials',

    valuesFile: 'apps/payment-service/values-dev.yaml'
)