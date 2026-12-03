# Security and Privacy Controls

## Technical Security Controls
* All client server and API communications enforce **HTTPS with TLS 1.3** to prevent interception on public Wifi networks.
* Credit/debit card numbers never touch Beautiful Saigon's server. All card data will be tokenized via an established PCI-DSS Level 1 third-party payment gateway.
* Customer passwords use modern cryptographic algorithms, paired with HTTP only secure session tokens.
* Strict server-side validation prevents SQL injection, cross-site scripting (XSS), and malformed order payloads.

## Ethical Data Privacy and Retention
* Customer accounts and order histories are never sold or shared with third-party advertisers.
* If the platform is deprecated, customers will receive 30 days' notice. Historical records will be securely archived, and all active API keys and database tokens will be revoked.
