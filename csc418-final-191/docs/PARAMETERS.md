# Personal parameters — FA23-BSE-191
| Parameter | Calculation | Value |
|---|---|---:|
| N | Last three digits | 191 |
| Application host port | 8000 + 191 | 8191 |
| K | (191 mod 9) + 2 | 4 |
| C | 191 mod 13 | 9 |
| Personal formula | score(x) = x × 4 + 9 | 4x + 9 |
| score(2) | 2 × 4 + 9 | 17 |
| score(5) | 5 × 4 + 9 | 29 |
| HighCPU | 60 + 5 × (191 mod 4) | 75% |
| Scrape interval | 191 mod 3 = 2 | 20s |
| Image/container | shopcalc-N | shopcalc-191 |
The Java server listens on container port 8080; Docker publishes it on host port 8191.
