# CLIENT WORKFLOW MANAGER

A simple web application that helps commission artists and other service providers track client orders from request to completion.

## Features

- Separate client and provider dashboards
- Order form for name, description and due date
- Input validation (required fields and future due dates)
- Provider can set and edit price and stage
- Archive for completed or denied orders
- Delete orders
- Per-order chat between client and provider

## Tech Stack

- Java 17
- Spring Boot 3.2.4 (Spring Web, Validation)
- Thymeleaf
- HTML and CSS
- Maven

## Getting Started

### Prerequisites

- JDK 17 or newer
- Maven
- Git

### Installation

```bash
git clone https://github.com/basilarium/ClientWorkflowManager.git
cd ClientWorkflowManager
```

### Run

```bash
./mvnw spring-boot:run
```

Then open http://localhost:8080 in your browser.

## How to Use

1. Choose **I'm a client** and create a new order.
2. Return home and choose **I'm a provider**.
3. Set a price and choose a stage for the order.
4. Send messages from either dashboard. Refresh to see new replies.
5. Set the stage to **Complete** or **Denied**, then click **Archive**.

## Order Stages

Requested, Sketch, Lineart, Color, Render, Client Approval, Complete, Denied

## Project Structure

```
src/main/java/com/workflow/
  WorkflowApplication.java    starts the application
  controller/                 handles page requests and form submissions
  model/                      Commission and Stage
src/main/resources/
  templates/                  home, client, provider and order-form pages
  static/style.css            styling
  application.properties      configuration
pom.xml                       dependencies and build settings
```

## Known Limitations

- Orders and messages are stored in memory and reset when the app restarts
- There is no login, so all orders are visible on both dashboards

## Future Improvements

- User accounts and login
- Persistent database storage
- Invoices and deposit/payment verification
- Protected delivery of final files

## Author

Olive Essler ([@basilarium](https://github.com/basilarium))
