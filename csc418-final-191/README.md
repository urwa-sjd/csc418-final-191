# CSC418 Final Lab Exam — ShopCalc
Registration number: **FA23-BSE-191**

## Personal values
N `191`; host port `8191`; container port `8080`; formula `score(x)=4x+9`;
`score(2)=17`; `score(5)=29`; HighCPU `75%`; scrape interval `20s`;
image/container `shopcalc-191`.

## Local run
Requires Java 17 and Maven:
```bash
mvn clean test
mvn package
REG_NO=FA23-BSE-191 java -jar target/shopcalc.jar
```
In another terminal:
```bash
curl -i "http://localhost:8080/score?x=2"
curl -i "http://localhost:8080/score?x=5"
curl -i "http://localhost:8080/score"
curl -i "http://localhost:8080/score?x=abc"
```
The last two requests must return HTTP 400.

## Docker
```bash
docker build -t shopcalc-191:local .
docker rm -f shopcalc-191 2>/dev/null || true
docker run -d --restart unless-stopped --name shopcalc-191 -e REG_NO=FA23-BSE-191 -p 8191:8080 shopcalc-191:local
curl "http://localhost:8191/score?x=2"
curl "http://localhost:8191/score?x=5"
```

## GitHub Actions
Create `csc418-final-191`, push this project to `main`. The workflow tests first, then builds both Linux architectures without pushing to a registry.

## Jenkins
Create a Pipeline job using **Pipeline script from SCM**, Git, repository URL, branch `*/main`, script path `Jenkinsfile`. The agent needs Java 17, Maven, Docker and permission to use the Docker daemon. Poll SCM is in the Jenkinsfile. The pipeline requests manual approval before replacing the running container.

## Ansible / Prometheus on Amazon Linux 2023
Install Ansible, then from project root:
```bash
cd ansible
sudo ansible-playbook -i localhost, -c local site.yml
sudo ansible-playbook -i localhost, -c local site.yml
```
The second successful run should show `changed=0`. Prometheus UI is port 9090. Node exporter binds only to `127.0.0.1:9100`; do not open 9100 in the security group.

## Important environment checks
- Use the required single Amazon Linux 2023 EC2 instance in us-east-1 and lab swap configuration.
- Jenkins, Docker, Java 17, Maven and Ansible must be installed as in the labs.
- Replace `MY_PUBLIC_IP/32` in the security group plan with your actual public IP.
- Ensure the Jenkins service user can run Docker. Adding Jenkins to the docker group grants powerful host-level access.
- Ansible downloads pinned Linux AMD64 releases for the required x86_64 t3.small.
- The playbook and pipeline must be tested on your actual EC2 instance before collecting evidence.
- No passwords, tokens, AWS keys or private addresses belong in this repository.

## Scope notes
The CI workflow builds multi-platform images but does not push them to a registry; the requirement asks for image build. If publication is later required, configure a registry and GitHub Actions secrets, never hard-code credentials.
