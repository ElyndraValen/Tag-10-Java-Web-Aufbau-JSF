# ⚡ Quick Start Guide - Java Web Aufbau Tag 10

## 🎯 In 5 Minuten lauffähig!

### Schritt 1: Datenbank (1 Minute)

Starte **MariaDB** (z.B. via XAMPP) und führe aus:

```sql
CREATE DATABASE javafleetdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

**Das war's!** Tabellen werden automatisch erstellt.

---

### Schritt 2: Payara JDBC konfigurieren (2 Minuten)

1. Öffne Admin Console: `http://localhost:4848`
2. **Resources → JDBC → JDBC Connection Pools → New**
   - Pool Name: `JavaFleetPool`
   - Resource Type: `javax.sql.DataSource`
   - Database Driver: `MariaDB`
   - ServerName: `localhost`
   - PortNumber: `3306`
   - DatabaseName: `javafleetdb`
   - User: `root`
   - Password: *(dein Password)*
3. **Resources → JDBC → JDBC Resources → New**
   - JNDI Name: `jdbc/javafleetdb`
   - Pool Name: `JavaFleetPool`

**Fertig!**

---

### Schritt 3: Projekt deployen (1 Minute)

1. Projekt in **NetBeans** öffnen
2. Rechtsklick → **Clean and Build**
3. Rechtsklick → **Run**

**Browser öffnet sich automatisch!** 🚀

---

### Schritt 4: Testdaten (1 Minute)

Führe in MariaDB aus:

```sql
USE javafleetdb;

INSERT INTO products (name, description, price, stock) VALUES
('Java Web Basic', 'Servlets, JSP, JSTL', 199.99, 50),
('Java Web Aufbau', 'Filter, Tags, JPA, JSF', 299.99, 30),
('Spring Boot', 'Microservices', 399.99, 20);
```

**Reload die Produktseite – fertig!** ✅

---

## 🔥 URL öffnen:

**Homepage:**  
http://localhost:8080/java-web-aufbau-tag10/

**Produktverwaltung:**  
http://localhost:8080/java-web-aufbau-tag10/product-list.xhtml

---

## ❓ Probleme?

### "JNDI Name not found"
→ JDBC Resource fehlt! Check Schritt 2.

### "Table not found"
→ `persistence.xml` hat `drop-and-create` – Tabellen werden automatisch erstellt.  
Falls nicht, führe manuell aus:
```sql
CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    price DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL
);
```

### "Bean not Serializable"
→ Sollte nicht passieren – alle Beans sind bereits `Serializable`!

---

## 📚 Vollständige Doku

Siehe **README.md** für:
- Ausführliche Setup-Anleitung
- Projektstruktur-Erklärung
- Code-Walkthrough
- Troubleshooting-Guide

---

**Happy Coding! 🚀**

—  
Java Fleet Systems Consulting
