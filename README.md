# Java Web Aufbau - Tag 10: JSF (JavaServer Faces)

![Java Fleet Systems](https://img.shields.io/badge/Java%20Fleet-Systems%20Consulting-orange)
![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-10.0-blue)
![JSF](https://img.shields.io/badge/JSF-4.0-green)
![Java](https://img.shields.io/badge/Java-21%20LTS-red)

## 🚀 Über dieses Projekt

Dies ist das **vollständige Beispielprojekt** zu **Tag 10** des **Java Web Aufbau Kurses** von **Java Fleet Systems Consulting**.

Alle Code-Beispiele aus dem Artikel auf [java-developer.online](https://www.java-developer.online/tag-10-jsf-im-javaserver-faces) sind hier in einem funktionsfähigen Maven-Projekt zusammengefasst.

### 🎯 Was du hier lernst:

- ✅ **JSF-Architektur**: Facelets, Managed Beans, Lifecycle
- ✅ **Komponentenbasierte Entwicklung**: UI-Components mit Data Binding
- ✅ **CDI-Integration**: `@ViewScoped`, `@RequestScoped`, Dependency Injection
- ✅ **Bean Validation**: Deklarative Validierung mit Annotations
- ✅ **JPA-Integration**: CRUD-Operationen mit EntityManager
- ✅ **AJAX**: Partial Page Updates ohne Full-Reload
- ✅ **Facelets Templates**: Master-Template-System
- ✅ **Navigation**: Outcome-basierte Navigation

---

## 📋 Voraussetzungen

### Software-Anforderungen:

| Software | Version | Download |
|----------|---------|----------|
| **JDK** | 21 LTS | [Oracle](https://www.oracle.com/java/technologies/downloads/) / [OpenJDK](https://adoptium.net/) |
| **Apache NetBeans** | 22+ | [netbeans.apache.org](https://netbeans.apache.org/download/) |
| **Payara Server** | 6.x | [payara.fish](https://www.payara.fish/downloads/) |
| **MariaDB** | 11.6.2+ | [mariadb.org](https://mariadb.org/download/) oder [XAMPP](https://www.apachefriends.org/) |
| **Maven** | 3.9+ | (in NetBeans bereits integriert) |

### Alternativ zu Payara:

- **GlassFish 7.x** (Jakarta EE 10 kompatibel)
- **WildFly 31+** (Jakarta EE 10 kompatibel)

---

## 🛠️ Setup-Anleitung

### Schritt 1: Datenbank erstellen

Starte MariaDB (z.B. über XAMPP) und erstelle die Datenbank:

```sql
CREATE DATABASE javafleetdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

**Keine Tabellen erstellen!** JPA generiert diese automatisch beim ersten Deployment.

---

### Schritt 2: Payara Server JDBC Connection Pool konfigurieren

1. Starte Payara Server Admin Console: `http://localhost:4848`
2. Gehe zu: **Resources → JDBC → JDBC Connection Pools**
3. Klicke: **New...**

**Pool-Einstellungen:**

| Feld | Wert |
|------|------|
| Pool Name | `JavaFleetPool` |
| Resource Type | `javax.sql.DataSource` |
| Database Driver Vendor | `MariaDB` |

Klicke **Next**, dann unter **Additional Properties**:

| Property | Value |
|----------|-------|
| ServerName | `localhost` |
| PortNumber | `3306` |
| DatabaseName | `javafleetdb` |
| User | `root` |
| Password | *(dein MariaDB Password, oft leer bei XAMPP)* |

Klicke **Finish**, dann **Ping** zum Testen!

---

### Schritt 3: JDBC Resource erstellen

1. Gehe zu: **Resources → JDBC → JDBC Resources**
2. Klicke: **New...**

**Resource-Einstellungen:**

| Feld | Wert |
|------|------|
| JNDI Name | `jdbc/javafleetdb` |
| Pool Name | `JavaFleetPool` |

Klicke **OK**.

---

### Schritt 4: Projekt in NetBeans öffnen

1. **NetBeans öffnen**
2. **File → Open Project**
3. Wähle das Verzeichnis `java-web-aufbau-tag10`
4. Projekt wird als Maven-Projekt erkannt

---

### Schritt 5: Payara Server in NetBeans konfigurieren

Falls noch nicht geschehen:

1. **Tools → Servers → Add Server**
2. Wähle: **Payara Server**
3. Installation Directory: `/path/to/payara6`
4. Domain: `domain1`
5. Username: `admin`, Password: *(bei Erstinstallation oft leer)*

---

### Schritt 6: Projekt bauen und deployen

1. **Rechtsklick auf Projekt → Clean and Build**
2. **Rechtsklick auf Projekt → Run**

NetBeans:
- Baut das WAR-File
- Deployed es zu Payara
- Öffnet Browser mit: `http://localhost:8080/java-web-aufbau-tag10/`

---

### Schritt 7: Testdaten erstellen (optional)

Beim ersten Start ist die Datenbank leer. Du kannst über das UI Testprodukte anlegen:

1. Gehe zu: **Produktverwaltung**
2. Klicke: **Neues Produkt erstellen**
3. Fülle das Formular aus und speichere

**Oder** nutze folgendes SQL-Script:

```sql
USE javafleetdb;

INSERT INTO products (name, description, price, stock) VALUES
('Java Web Basic Kurs', 'Einführung in Servlets, JSP und JSTL', 199.99, 50),
('Java Web Aufbau Kurs', 'Filter, Listener, Custom Tags, JPA, JSF', 299.99, 30),
('Spring Boot Masterclass', 'Von Basics bis Microservices', 399.99, 20),
('PrimeFaces Guide', 'UI-Components für JSF', 149.99, 15);
```

---

## 📁 Projektstruktur

```
java-web-aufbau-tag10/
├── pom.xml                                  # Maven Dependencies
├── README.md                                # Diese Datei
├── src/
│   └── main/
│       ├── java/
│       │   └── com/javafleet/
│       │       ├── entity/
│       │       │   └── Product.java         # JPA Entity mit Bean Validation
│       │       ├── service/
│       │       │   └── ProductService.java  # Business Logic (EJB)
│       │       └── bean/
│       │           ├── ProductListBean.java # List View (RequestScoped)
│       │           └── ProductEditBean.java # Edit View (ViewScoped)
│       ├── resources/
│       │   └── META-INF/
│       │       └── persistence.xml          # JPA-Konfiguration
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── web.xml                  # JSF-Konfiguration
│           │   └── templates/
│           │       └── template.xhtml       # Master-Template
│           ├── resources/
│           │   └── css/
│           │       └── style.css            # Java Fleet Dark Theme
│           ├── index.xhtml                  # Homepage
│           ├── product-list.xhtml           # Produktliste (AJAX-Suche)
│           └── product-edit.xhtml           # Create/Update Formular
```

---

## 🎨 Design: Java Fleet Style

Das UI verwendet den **Java Fleet Dark Theme**:

- **Hintergrund:** `#1a1a1a` (Dark)
- **Überschriften:** `#ff8c00` (Orange)
- **Text:** `#ffffff` (White)
- **Akzente:** `#ff8c00` (Orange Buttons/Links)

Inspiriert von [java-developer.online](https://www.java-developer.online)

---

## 🧪 Features im Detail

### 1. Product Entity (JPA)

```java
@Entity
@Table(name = "products")
public class Product implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Name ist erforderlich")
    @Size(min = 3, max = 100)
    private String name;

    @NotNull
    @DecimalMin(value = "0.01")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal price;

    @NotNull
    @Min(0)
    private Integer stock;

    // Getter/Setter
}
```

**Bean Validation Annotations** sorgen für automatische Server-Side Validation!

---

### 2. ProductService (EJB)

```java
@Stateless
public class ProductService {

    @PersistenceContext(unitName = "JavaFleetPU")
    private EntityManager em;

    public List<Product> findAll() {
        return em.createNamedQuery("Product.findAll", Product.class)
                 .getResultList();
    }

    public Product create(Product product) {
        em.persist(product);
        return product;
    }

    // update, delete, etc.
}
```

**Stateless EJB** mit automatischem Transaction-Management!

---

### 3. ProductListBean (RequestScoped)

```java
@Named
@RequestScoped
public class ProductListBean implements Serializable {

    @Inject
    private ProductService productService;

    private List<Product> products;
    private String searchTerm = "";

    @PostConstruct
    public void init() {
        loadProducts();
    }

    public void search() {
        // AJAX-Listener für Live-Search
        loadProducts();
    }
}
```

**RequestScoped** für Liste, da keine View-State benötigt wird.

---

### 4. ProductEditBean (ViewScoped)

```java
@Named
@ViewScoped
public class ProductEditBean implements Serializable {

    @Inject
    private ProductService productService;

    private Product product;
    private boolean editMode = false;

    @PostConstruct
    public void init() {
        // Parameter auslesen
        Map<String, String> params = FacesContext.getCurrentInstance()
                .getExternalContext().getRequestParameterMap();

        String idParam = params.get("id");

        if (idParam != null) {
            // Edit-Modus
            product = productService.findById(Long.parseLong(idParam));
            editMode = true;
        } else {
            // Create-Modus
            product = new Product();
        }
    }

    public String save() {
        if (editMode) {
            productService.update(product);
        } else {
            productService.create(product);
        }
        return "product-list?faces-redirect=true";
    }
}
```

**ViewScoped** behält Bean-State über Postbacks hinweg (wichtig für Validierung!).

**WICHTIG:** ViewScoped Beans **MÜSSEN** `Serializable` implementieren!

---

### 5. Facelets Views

**Template.xhtml** (Master-Template):

```xml
<html xmlns="http://www.w3.org/1999/xhtml"
      xmlns:h="jakarta.faces.html"
      xmlns:ui="jakarta.faces.facelets">
<h:head>
    <title><ui:insert name="title">Default Title</ui:insert></title>
    <h:outputStylesheet library="css" name="style.css"/>
</h:head>
<h:body>
    <header>
        <!-- Header mit Java Fleet Branding -->
    </header>

    <div class="container">
        <h:messages/>
        <ui:insert name="content">Default Content</ui:insert>
    </div>

    <footer>
        <!-- Footer -->
    </footer>
</h:body>
</html>
```

**product-list.xhtml** (nutzt Template):

```xml
<ui:composition template="/WEB-INF/templates/template.xhtml">
    <ui:define name="title">Produktliste</ui:define>
    <ui:define name="content">
        <h2>Produktverwaltung</h2>

        <h:form>
            <!-- AJAX-Search -->
            <h:inputText value="#{productListBean.searchTerm}">
                <f:ajax event="keyup" 
                        listener="#{productListBean.search}" 
                        render="productTable"/>
            </h:inputText>

            <!-- DataTable -->
            <h:dataTable id="productTable" 
                         value="#{productListBean.products}" 
                         var="product">
                <h:column>
                    <f:facet name="header">Name</f:facet>
                    #{product.name}
                </h:column>
                <!-- ... -->
            </h:dataTable>
        </h:form>
    </ui:define>
</ui:composition>
```

---

## 🔥 JSF Key Features demonstriert

### ✅ Data Binding

```xml
<!-- Formular → Bean automatisch -->
<h:inputText value="#{productEditBean.product.name}"/>
```

JSF synchronisiert automatisch `<h:inputText>` ↔ `product.name`.

---

### ✅ Bean Validation

```java
@NotNull(message = "Name ist erforderlich")
@Size(min = 3, max = 100)
private String name;
```

```xml
<h:inputText value="#{productEditBean.product.name}"/>
<h:message for="nameInput"/>
```

Validierung läuft automatisch im **JSF-Lifecycle Phase 3!**

---

### ✅ AJAX Partial Updates

```xml
<h:inputText value="#{searchBean.term}">
    <f:ajax event="keyup" 
            listener="#{searchBean.search}" 
            render="results"/>
</h:inputText>

<h:panelGroup id="results">
    <!-- Wird automatisch neu gerendert! -->
</h:panelGroup>
```

**Kein Full-Reload!** Nur `results` wird aktualisiert.

---

### ✅ Navigation

```java
public String save() {
    productService.update(product);
    return "product-list?faces-redirect=true"; // Redirect!
}
```

**Outcome-basiert:** Method-Return-Value bestimmt Ziel-View.

---

## 🐛 Troubleshooting

### Problem: "JNDI Name not found: jdbc/javafleetdb"

**Lösung:** JDBC Resource in Payara nicht konfiguriert!

1. Admin Console: `http://localhost:4848`
2. Resources → JDBC → JDBC Resources
3. Erstelle `jdbc/javafleetdb` mit Pool `JavaFleetPool`

---

### Problem: "Bean is not Serializable"

**Fehler:**
```
java.io.NotSerializableException: com.javafleet.bean.ProductEditBean
```

**Lösung:** ViewScoped Beans MÜSSEN `Serializable` implementieren!

```java
@Named
@ViewScoped
public class ProductEditBean implements Serializable {
    private static final long serialVersionUID = 1L;
    // ...
}
```

---

### Problem: "Table 'products' doesn't exist"

**Lösung:** JPA hat Tabelle nicht erstellt!

**Check `persistence.xml`:**

```xml
<property name="jakarta.persistence.schema-generation.database.action" 
          value="drop-and-create"/>
```

**Oder manuell erstellen:**

```sql
CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    price DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL
);
```

---

### Problem: "JSF Page shows blank"

**Häufigste Ursachen:**

1. **File Extension falsch:** Muss `.xhtml` sein!
2. **FacesServlet Mapping fehlt** in `web.xml`:
   ```xml
   <servlet-mapping>
       <servlet-name>Faces Servlet</servlet-name>
       <url-pattern>*.xhtml</url-pattern>
   </servlet-mapping>
   ```
3. **JSF Libraries fehlen:** Bei Payara/GlassFish NICHT nötig! Bei Tomcat → Mojarra hinzufügen.

---

## 📚 Weiterführende Links

### Java Fleet Kurs:

- [Java Web Basic Kurs](https://www.java-developer.online/java-web-basic/)
- [Java Web Aufbau Kurs](https://www.java-developer.online/java-web-aufbau/)
- [Tag 10: JSF Artikel](https://www.java-developer.online/tag-10-jsf-im-javaserver-faces)

### Jakarta EE Dokumentation:

- [Jakarta Faces Specification](https://jakarta.ee/specifications/faces/)
- [Jakarta EE Tutorial](https://eclipse-ee4j.github.io/jakartaee-tutorial/)
- [Payara Docs](https://docs.payara.fish/)

### JSF Resources:

- [Baeldung JSF Tutorial](https://www.baeldung.com/jsf)
- [PrimeFaces Showcase](https://www.primefaces.org/showcase/)
- [BalusC JSF Blog](https://balusc.omnifaces.org/2006/09/debug-jsf-application.html)

---

## 👥 Credits

Dieses Projekt wurde erstellt von:

**Elyndra Valen**  
Senior Developer bei Java Fleet Systems Consulting  
elyndra@java-developer.online

Im Rahmen des **Java Web Aufbau Kurses** auf [java-developer.online](https://www.java-developer.online)

---

## 📄 Lizenz

Dieses Projekt steht unter der **MIT License**.

Du darfst:
- ✅ Den Code für Lernzwecke nutzen
- ✅ Modifizieren und erweitern
- ✅ In eigenen Projekten verwenden

**Attribution appreciated, aber nicht erforderlich!**

---

## 🎉 Viel Erfolg!

Du hast **Tag 10** und damit den **gesamten Java Web Aufbau Kurs** abgeschlossen!

**Was du jetzt kannst:**

- ✅ Production-Ready Jakarta EE Anwendungen bauen
- ✅ JPA für komplexe Datenmodelle nutzen
- ✅ JSF-Anwendungen mit CRUD-Operationen entwickeln
- ✅ Custom Tags und Filter implementieren
- ✅ Security mit Container-Auth und Jakarta Security API

**Next Steps:**

- 🚀 [Spring Boot Kurs](https://www.java-developer.online) (Coming Soon!)
- 🎨 [PrimeFaces Advanced](https://www.primefaces.org/) (UI-Component Library)
- 🔥 [JAX-RS REST-APIs](https://jakarta.ee/specifications/restful-ws/) (RESTful Services)

**Happy Coding! 🚀**

—  
**Java Fleet Systems Consulting**  
*Where Java meets pragmatism.*
