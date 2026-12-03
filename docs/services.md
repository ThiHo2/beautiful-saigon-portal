# Microservices Architecture

In order to keep the portal maintainable and allow independent updates without taking the entire cafe offline, backend functionality is separated into four services:

|Service|Responsibility|Data Managed|
|:---|:---:|:---:|
|Menu and Localization Service|Serves bilingual(English/Vietnamese) menu items, pricing, availability status and customization rules|Menu items, transaltions, and modifiers|
|Order and Pickup Services|Validates carts, schedules pickup windows, saves previous orders, and routes tickets to the KDS| Active orders, pickup slots, order history|
|Payment Integration Service|Interfaces with the third-party payment processor using single use payment tokens|Transaction references, payment status|
|Notification Services|Sends real time status updates to the customers(Received, preparing, ready for pickup)| Notification logs and customer preferences|
