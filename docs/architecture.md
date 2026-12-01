# Software Architecture

## Architectural Pattern: 

```mermaid
flowchart TD
  Client["Customer Web Portal (Mobile & Desktop Browser)"]
  KDS["In-Store Kitchen Display System (Barista Screen)"]
  API["Application Server / API Gateway"]
  DB["Cloud Database: Menu, Users, Order History"]
  Pay["Third-Party Payment Gateway (PCI-DSS Tokenized)"]
  Notify["Notification Service (Push Alerts)"]

  CLient <--> |HTTPS / TLS 1.3| API
  API <--> DB
  API <--> |Tokenized Payment| Pay
  API <--> |Real Time Order JSON| KDS
  KDS <--> |Status Update| API
  API <--> |Order Ready Alert| Notify
```
## Architectural Trade-Off:

|Criteria|Third-party Delivery Integration|Custom Integrated Web Portal|
|:-|:-:|:-:|
|Cost|Low|Moderate|
|Ongoing Fees|About 15%-30% per transaction commission fees|Low recurring hosting and payment processing cost|
|Brand and Menu Control|Limited customization|Full control over custom Vietnamese drink and bakery motifications|
|Customer Data Ownership|Third-party retains customer data|Beautiful Saigon retains 100% of customer data|
