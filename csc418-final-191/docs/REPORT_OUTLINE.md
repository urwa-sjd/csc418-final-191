# FA23-BSE-191 Final Lab Report — ShopCalc
Write the report in your own words. Insert real screenshots with visible timestamps, GitHub Actions run numbers, Jenkins build numbers, and actual error messages. Never invent evidence.
## 1. Personal parameter table
Use `PARAMETERS.md`.
## 2. Architecture diagram
Draw your own diagram showing GitHub, GitHub Actions, Jenkins, Docker, ShopCalc, Ansible, Prometheus, node_exporter and EC2.
## 3. R1 — Maven application
Explain formula `4x + 9`, `/score?x=`, HTTP 400 handling and score tests. Attach passing `mvn test` output.
## 4. R2 — Docker
Explain Java 17 image, container name, `REG_NO` and port mapping. Attach real build, `docker ps` and curl evidence.
## 5. R3 — GitHub Actions
Explain test-before-build and AMD64/ARM64 build. Attach successful run and E1 failed run.
## 6. R4 — Jenkins
Explain Poll SCM, build/test/package, JUnit report, JAR artifact, image tag, approval timeout, deployment and smoke test.
## 7. R5/R6 — Monitoring
Explain Ansible idempotence, Jinja2 variables, promtool validation, handlers, scrape targets and alerts. Attach first and second runs and Prometheus targets/alerts.
## 8. R7 — Security group
Include the final actual rules and mask source IP addresses.
## 9. Experiments
E1: record actual failed GitHub Actions/Jenkins runs, blocked deployment and subsequent fix.
E2: record docker stop, Pending → Firing, Jenkins redeploy and Inactive.
E3: record node_exporter stop, DOWN, Ansible repair (`changed=1`) and UP.
## 10. Incident journal
For two real errors, include exact message, cause, fix and screenshot.
## 11. Conclusion
Summarize what you implemented and learned.
