
<div align="center">
  <img src="src/main/resources/images/banner.webp" alt="Visita Banner" width="100%">
</div>
<br />
<div align="center">
  <img src="https://img.shields.io/badge/Java-11+-orange?style=for-the-badge&logo=java" alt="Java">
  <img src="https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven" alt="Maven">
  <img src="https://img.shields.io/badge/MongoDB-Database-brightgreen?style=for-the-badge&logo=mongodb" alt="MongoDB">
  <br />
  <br />
  <a href="https://mercadosy.github.io/visita/"><strong>Website</strong></a>
</div>

<br />

## ⓘ About Visita

**Visita** is a visitor logging system designed to replace traditional paper logbooks. It provides a simple, efficient, and secure way for organizations to manage and track visitor information.

<br />

## ☰ Features

<table>
  <thead>
    <tr>
      <th width="20%">Category</th>
      <th width="25%">Feature</th>
      <th>Description</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td rowspan="2"><strong>Visitor Logging</strong></td>
      <td>Digital Time-In</td>
      <td>Visitors can easily enter their details (Name, Address, Purpose, etc.) to check in.</td>
    </tr>
    <tr>
      <td>Quick Time-Out</td>
      <td>A simplified time-out process requiring only the visitor's name to check out.</td>
    </tr>
    <tr>
      <td rowspan="2"><strong>Admin Panel</strong></td>
      <td>Log Auditing</td>
      <td>Admins can view visitor logs for any specific day.</td>
    </tr>
    <tr>
      <td>Secure Access</td>
      <td>The admin panel is protected by a login system to prevent unauthorized access.</td>
    </tr>
  </tbody>
</table>

<br />

## 𖦏 Build and Run

### Prerequisites

*   **Java Development Kit (JDK)**: Version 11 or higher.
*   **Apache Maven**:  [Official installation guide](https://maven.apache.org/install.html).
*   **MongoDB**: A local instance or a connection string (MongoDB Atlas).

### 1. Clone the Repository

```bash
git clone https://github.com/MercadoSY/Visita.git
```

### 2. Configure the Database

1.  Navigate to `src/main/resources/`.
2.  **Rename** the file `config.properties.template` to **`config.properties`**.
3.  Open `config.properties` and edit the `mongodb.uri` value to point to your MongoDB instance.
4.  Ensure your MongoDB database contains a database named `visitorLogDB` with two collections: `logs` and `admins`. You must add at least one admin document to the `admins` collection for login to work.

### 3. Build the Project
Open a terminal in the project's root directory and run the following command:

```bash
mvn clean package
```
This file will be located at `target/visita-1.0.0.jar`.

### 4. Run the Application
```bash
java -jar target/visita-1.0.0.jar
```

<br />

## 모 Technology Stack

*   **Core**: Java (JDK 11+)
*   **User Interface**: Java Swing
*   **UI**: FlatLaf
*   **Database**: MongoDB
*   **Build Tool**: Apache Maven

<br />

## © Credits & Attributions

*   **Icons**: Icons are provided by [Flaticon](https://www.flaticon.com/).
*   **UI Theme**: UI looks are provided by [FlatLaf](https://www.formdev.com/flatlaf/).

<br />

## ꗃ License

This project is licensed under the [Creative Commons Attribution-NonCommercial 4.0 International License](http://creativecommons.org/licenses/by-nc/4.0/).

<a rel="license" href="http://creativecommons.org/licenses/by-nc/4.0/"><img alt="Creative Commons License" style="border-width:0" src="https://i.creativecommons.org/l/by-nc/4.0/88x31.png" /></a>

You are free to share and adapt the code for any **non-commercial purpose**. You may **not** use this project for commercial purposes without permission.