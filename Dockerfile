FROM mcr.microsoft.com/playwright/java:v1.48.0-jammy

USER root

ENV DEBIAN_FRONTEND=noninteractive
ENV JENKINS_HOME=/var/jenkins_home
ENV JENKINS_VERSION=2.504.1

# Install required tools
RUN apt-get update && \
    apt-get install -y --no-install-recommends \
    curl \
    wget \
    git \
    maven \
    docker.io \
    sudo \
    ca-certificates \
    fontconfig \
    fonts-dejavu-core \
    openssh-client \
    && apt-get clean && \
    rm -rf /var/lib/apt/lists/*

# The Playwright base image already has a user/group with UID/GID 1000 (pwuser/pwuser)
# Rename them to jenkins instead of creating new ones
RUN groupmod -n jenkins pwuser && \
    usermod -l jenkins -d $JENKINS_HOME -m pwuser && \
    mkdir -p $JENKINS_HOME && \
    chown -R jenkins:jenkins $JENKINS_HOME

# Download Jenkins WAR directly - no systemd needed
RUN mkdir -p /usr/share/jenkins && \
    wget -q https://get.jenkins.io/war-stable/${JENKINS_VERSION}/jenkins.war \
    -O /usr/share/jenkins/jenkins.war && \
    chown -R jenkins:jenkins /usr/share/jenkins

# Create admin user via Groovy init script
RUN mkdir -p /var/jenkins_home/init.groovy.d
COPY init_admin.groovy /var/jenkins_home/init.groovy.d/init_admin.groovy
RUN chown -R jenkins:jenkins /var/jenkins_home/init.groovy.d

# Add GitHub to known_hosts so SSH doesn't reject it
RUN mkdir -p /etc/ssh && \
    ssh-keyscan -t ed25519,rsa,ecdsa github.com >> /etc/ssh/ssh_known_hosts 2>/dev/null

# Add jenkins to docker group so it can use the Docker socket
RUN groupadd -f docker && usermod -aG docker jenkins

# Set Maven environment
ENV MAVEN_HOME=/usr/share/maven
ENV PATH=$MAVEN_HOME/bin:$PATH

EXPOSE 8080 50000

VOLUME $JENKINS_HOME

USER jenkins

CMD ["java", "-Xmx1024m", \
     "-Djenkins.install.runSetupWizard=false", \
     "-jar", "/usr/share/jenkins/jenkins.war", \
     "--httpPort=8080"]