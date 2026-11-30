@Library('company-ci-library') _

buildAndDeploy(
    appName: 'payment-service',
    ecrRepository: 'payment-service',
    eksCluster: 'retail-dev-cluster',

    // GitOps configuration
    gitOpsRepo: 'https://github.com/satapathytanmay/retail-gitops.git',
    gitOpsBranch: 'main',
    gitOpsCredentialsId: 'github-gitops-credentials',

    // Deployment configuration
    targetEnv: 'dev',
    valuesFile: 'apps/payment-service/values-dev.yaml'
)
