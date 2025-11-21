# 📊 Java Web Aufbau Tag 10 - Projektübersicht

## 🎨 Features im Überblick

```
┌────────────────────────────────────────────────────────────┐
│                    JSF CRUD APPLICATION                     │
│                  Java Fleet Systems Style                   │
├────────────────────────────────────────────────────────────┤
│                                                             │
│  🏠 Homepage (index.xhtml)                                  │
│     ├─ Willkommensnachricht                                │
│     ├─ Feature-Übersicht                                   │
│     ├─ Technologie-Stack-Tabelle                           │
│     └─ Navigation zur Produktverwaltung                    │
│                                                             │
│  📦 Produktliste (product-list.xhtml)                       │
│     ├─ 🔍 AJAX Live-Search (keyup event)                   │
│     ├─ 📊 DataTable mit allen Produkten                    │
│     ├─ ✏️  Edit-Button (per Produkt)                       │
│     ├─ 🗑️  Delete-Button mit Confirmation                  │
│     └─ ➕ "Neues Produkt" Button                           │
│                                                             │
│  ✏️  Produkt bearbeiten (product-edit.xhtml)               │
│     ├─ Create/Update Form (dynamisch)                      │
│     ├─ Bean Validation (client + server)                   │
│     ├─ Error Messages per Field                            │
│     ├─ Submit → Speichern + Redirect                       │
│     └─ Cancel → Zurück zur Liste                           │
│                                                             │
└────────────────────────────────────────────────────────────┘
```

---

## 🏗️ Architektur-Layers

```
┌─────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                    │
│                   (Facelets - XHTML)                     │
├─────────────────────────────────────────────────────────┤
│  • template.xhtml     → Master-Template                 │
│  • index.xhtml        → Homepage                        │
│  • product-list.xhtml → Liste + AJAX-Search             │
│  • product-edit.xhtml → Create/Update Form              │
│  • style.css          → Dark/Orange/White Theme         │
└─────────────────────────────────────────────────────────┘
                            ↕ (Data Binding via EL)
┌─────────────────────────────────────────────────────────┐
│                   CONTROLLER LAYER                       │
│                   (Managed Beans - CDI)                  │
├─────────────────────────────────────────────────────────┤
│  • ProductListBean    → @RequestScoped                  │
│  • ProductEditBean    → @ViewScoped (Serializable!)     │
└─────────────────────────────────────────────────────────┘
                            ↕ (@Inject)
┌─────────────────────────────────────────────────────────┐
│                    BUSINESS LAYER                        │
│                    (Service - EJB)                       │
├─────────────────────────────────────────────────────────┤
│  • ProductService     → @Stateless                      │
│      - findAll()                                        │
│      - findById(id)                                     │
│      - searchByName(term)                               │
│      - create(product)                                  │
│      - update(product)                                  │
│      - delete(id)                                       │
└─────────────────────────────────────────────────────────┘
                            ↕ (@PersistenceContext)
┌─────────────────────────────────────────────────────────┐
│                   PERSISTENCE LAYER                      │
│                      (JPA Entity)                        │
├─────────────────────────────────────────────────────────┤
│  • Product Entity     → @Entity                         │
│      - @Id, @GeneratedValue                             │
│      - @NotNull, @Size, @DecimalMin (Bean Validation)   │
│      - Named Queries                                    │
└─────────────────────────────────────────────────────────┘
                            ↕ (JDBC)
┌─────────────────────────────────────────────────────────┐
│                      DATABASE LAYER                      │
│                      (MariaDB 11.6+)                     │
├─────────────────────────────────────────────────────────┤
│  • Table: products                                      │
│      - id (BIGINT, AUTO_INCREMENT, PK)                  │
│      - name (VARCHAR(100), NOT NULL)                    │
│      - description (VARCHAR(500))                       │
│      - price (DECIMAL(10,2), NOT NULL)                  │
│      - stock (INT, NOT NULL)                            │
└─────────────────────────────────────────────────────────┘
```

---

## 🔄 JSF Request-Lifecycle (vereinfacht)

```
HTTP GET /product-list.xhtml
         │
         ▼
┌────────────────────────┐
│ Phase 1: Restore View  │
│ - Component-Tree laden │
└────────┬───────────────┘
         │
         ▼
┌────────────────────────┐
│ Phase 6: Render        │
│ - View → HTML          │
└────────┬───────────────┘
         │
         ▼
    HTML Response


HTTP POST (Submit Form)
         │
         ▼
┌────────────────────────┐
│ Phase 1: Restore View  │
└────────┬───────────────┘
         │
         ▼
┌────────────────────────┐
│ Phase 2: Apply Values  │
│ - Request → Components │
└────────┬───────────────┘
         │
         ▼
┌────────────────────────┐
│ Phase 3: Validation    │
│ - Bean Validation!     │
└────────┬───────────────┘
         │ (bei Fehler → direkt zu Phase 6)
         ▼
┌────────────────────────┐
│ Phase 4: Update Model  │
│ - Components → Bean    │
└────────┬───────────────┘
         │
         ▼
┌────────────────────────┐
│ Phase 5: Invoke App    │
│ - Action ausführen     │
│ - save() / delete()    │
└────────┬───────────────┘
         │
         ▼
┌────────────────────────┐
│ Phase 6: Render        │
│ - Navigation           │
│ - Redirect             │
└────────┬───────────────┘
         │
         ▼
    HTTP Redirect
```

---

## 📂 Datei-Breakdown

### Java-Klassen (4 Dateien)

```
src/main/java/com/javafleet/

├── entity/
│   └── Product.java                  [110 Zeilen]
│       • JPA Entity (@Entity, @Table)
│       • Bean Validation (@NotNull, @Size, @DecimalMin)
│       • Named Queries
│       • Getter/Setter, equals, hashCode
│
├── service/
│   └── ProductService.java           [65 Zeilen]
│       • EJB (@Stateless)
│       • EntityManager (@PersistenceContext)
│       • CRUD-Methoden + Search
│
└── bean/
    ├── ProductListBean.java          [70 Zeilen]
    │   • @Named @RequestScoped
    │   • Liste anzeigen
    │   • AJAX-Search
    │   • Delete-Action
    │
    └── ProductEditBean.java          [115 Zeilen]
        • @Named @ViewScoped
        • Create/Update-Formular
        • Parameter-Auslesen (@PostConstruct)
        • Save-Action mit Navigation
```

### Facelets (4 Dateien)

```
src/main/webapp/

├── WEB-INF/
│   └── templates/
│       └── template.xhtml            [40 Zeilen]
│           • Master-Template
│           • Header/Footer
│           • ui:insert für Content
│
├── index.xhtml                       [110 Zeilen]
│   • Homepage
│   • Feature-Übersicht
│   • Technologie-Stack
│
├── product-list.xhtml                [130 Zeilen]
│   • DataTable mit Produkten
│   • AJAX-Suche (f:ajax)
│   • Edit/Delete-Buttons
│
└── product-edit.xhtml                [140 Zeilen]
    • Create/Update-Formular
    • Bean Validation
    • Error Messages
```

### Konfiguration (3 Dateien)

```
├── pom.xml                           [80 Zeilen]
│   • Maven Dependencies
│   • Jakarta EE 10
│   • Build-Plugins
│
├── src/main/resources/META-INF/
│   └── persistence.xml               [30 Zeilen]
│       • JPA Configuration
│       • DataSource (JNDI)
│       • Schema-Generation
│
└── src/main/webapp/WEB-INF/
    └── web.xml                       [50 Zeilen]
        • JSF Configuration
        • FacesServlet Mapping
        • Development Stage
```

### Styling (1 Datei)

```
src/main/webapp/resources/css/
└── style.css                         [350 Zeilen]
    • Dark Background (#1a1a1a)
    • Orange Headers (#ff8c00)
    • White Text (#ffffff)
    • Responsive Design
    • Button Styles
    • Table Styles
```

---

## 🎯 Key Features im Detail

### ✅ Data Binding (Automatic)

```xml
<!-- View: Formular -->
<h:inputText value="#{productEditBean.product.name}"/>
```

```java
// Controller: Bean
@Named @ViewScoped
public class ProductEditBean {
    private Product product;  // ← automatisch gefüllt!
}
```

**Magic:** JSF synchronisiert automatisch Input ↔ Bean-Property!

---

### ✅ Bean Validation (Declarative)

```java
// Entity
@NotNull(message = "Name ist erforderlich")
@Size(min = 3, max = 100)
private String name;
```

```xml
<!-- View -->
<h:inputText value="#{product.name}"/>
<h:message for="nameInput"/>  <!-- Fehler automatisch! -->
```

**Magic:** Validierung läuft automatisch in JSF-Lifecycle Phase 3!

---

### ✅ AJAX Partial Updates

```xml
<h:inputText value="#{searchBean.term}">
    <f:ajax event="keyup"           <!-- Bei jedem Tastendruck -->
            listener="#{searchBean.search}"  <!-- Methode aufrufen -->
            render="results"/>       <!-- Nur results rendern -->
</h:inputText>

<h:panelGroup id="results">
    <!-- Wird automatisch neu gerendert - OHNE Full-Reload! -->
</h:panelGroup>
```

**Magic:** Kein JavaScript nötig! JSF managed AJAX automatisch.

---

### ✅ Navigation (Outcome-based)

```java
public String save() {
    productService.update(product);
    return "product-list?faces-redirect=true";  // ← Navigation!
}
```

```xml
<h:commandButton value="Speichern" action="#{bean.save}"/>
```

**Magic:** Method-Return-Value bestimmt Ziel-View!

---

## 📊 Statistik

| Kategorie | Anzahl |
|-----------|--------|
| Java-Klassen | 4 |
| Facelets (XHTML) | 4 |
| Konfigurationsdateien | 3 |
| CSS-Dateien | 1 |
| **GESAMT** | **12 Dateien** |

| Code-Typ | Zeilen |
|----------|--------|
| Java | ~360 |
| XHTML | ~420 |
| XML | ~160 |
| CSS | ~350 |
| **GESAMT** | **~1290 Zeilen** |

---

## 🚀 Was du gelernt hast

Nach diesem Projekt kannst du:

- ✅ JSF-Anwendungen von Grund auf erstellen
- ✅ Facelets-Templates für konsistentes Layout nutzen
- ✅ Managed Beans mit korrekten Scopes (@ViewScoped, @RequestScoped)
- ✅ Data Binding zwischen View und Bean
- ✅ Bean Validation für robuste Formulare
- ✅ AJAX für bessere User Experience
- ✅ JPA für Datenbankzugriff
- ✅ Navigation und Redirects
- ✅ FacesMessages für User-Feedback

---

## 🎨 Design-Philosophy: Java Fleet Style

```
┌─────────────────────────────────────────────┐
│        "Dark. Clean. Professional."         │
├─────────────────────────────────────────────┤
│                                             │
│  🌑 Dark Background  → #1a1a1a             │
│  🔶 Orange Accents   → #ff8c00             │
│  ⚪ White Text       → #ffffff             │
│                                             │
│  Inspiriert von:                            │
│  → java-developer.online                    │
│  → Modern Developer Tools                   │
│  → Readability First                        │
│                                             │
└─────────────────────────────────────────────┘
```

**Warum dieser Style?**

- ✅ Professionell & modern
- ✅ Augenschonend für lange Coding-Sessions
- ✅ Orange = Java Fleet Brand-Color
- ✅ Hoher Kontrast für Lesbarkeit

---

## 🏆 Production-Ready Features

- ✅ **Error Handling**: FacesMessages für User-Feedback
- ✅ **Validation**: Server-Side Bean Validation
- ✅ **Security**: Prepared Statements via JPA (SQL-Injection-Safe)
- ✅ **Performance**: ViewScoped für effizientes State-Management
- ✅ **Maintainability**: Klare Layer-Trennung
- ✅ **UX**: AJAX für flüssige Interaktion
- ✅ **Responsive**: Mobile-friendly CSS

---

## 📚 Weiterführende Ideen

### Next Level:

- 🔐 **Security**: Login-System mit Jakarta Security API
- 📊 **Pagination**: DataTable mit Lazy Loading
- 📁 **File Upload**: Produktbilder hochladen
- 🎨 **PrimeFaces**: UI-Component-Library integrieren
- 🔔 **WebSocket**: Real-time Updates
- 📈 **Charts**: Verkaufsstatistiken visualisieren
- 🌐 **I18n**: Mehrsprachigkeit
- ✉️ **Email**: Bestätigungsmails bei Bestellung

---

**Das Projekt ist fertig! Zeit zu deployen! 🚀**

—  
**Java Fleet Systems Consulting**  
*Where Java meets pragmatism.*
