# Cloud-Based Software and Scalability Plan

## Cloud Hosting Strategy
* Hosted on managed cloud infrastructure with automated backups, automated scaling, and SSL/TLS certificate management.
* Configured to scale automatically during morning peaks (7:00 AM - 10:00 AM) to handle up to **200 concurrent user sessions** with page load times under **2 seconds**.
* 99% operational uptime during cafe business hours, supported by automated quick system checks every 60 seconds.

## Phased Pilot and Fallback Resilience
* Initial launch at a single location while monitoring cloud API latency and KDS sync.
* If KDS sync experiences latency, the system falls back to backup receipt printing so barista operations continue without being interrupted.
