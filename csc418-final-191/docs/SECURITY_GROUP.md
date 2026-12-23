# Security group plan — us-east-1
Replace `MY_PUBLIC_IP/32` with your current public IPv4 address. For SSH, use the AWS-managed EC2 Instance Connect prefix list for us-east-1 (`com.amazonaws.us-east-1.ec2-instance-connect`) as source.
| Port | Protocol | Source | Reason |
|---|---|---|---|
| 8191 | TCP | MY_PUBLIC_IP/32 | ShopCalc application access for examiner/admin only |
| 8080 | TCP | MY_PUBLIC_IP/32 | Jenkins UI access for examiner/admin only |
| 9090 | TCP | MY_PUBLIC_IP/32 | Prometheus UI access for examiner/admin only |
| 22 | TCP | EC2 Instance Connect managed prefix list | SSH only through managed connection service |
| 9100 | TCP | No inbound rule | Prometheus scrapes node_exporter locally; it is not public |
Never add `0.0.0.0/0` for these services.
