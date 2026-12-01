# Software Architecture

## Architectural Pattern: 

```mermaid
flowchart TD
  Client["Customer Web Portal (Mobile & Desktop Browser)"]
  KDS["In-Store Kitchen Display System (Barista Screen)"]
  API["Application Server / API Gateway"]
  DB[("Cloud Database: Menu, Users, Order History")]
  Pay["Third-Party Payment Gateway (PCI-DSS Tokenized)"]
  Notify["Notification Service (Push Alerts)"]

  CLient <--> |HTTPS / TLS 1.3| API
  API <--> DB
  API <--> |Tokenized Payment| Pay
  API <--> |Real Time Order JSON| KDS
  KDS <--> |Status Update| API
  API <--> |Order Ready Alert| Notify
```
