package com.javafleet.service;

import com.javafleet.entity.Product;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.inject.Inject;
import java.math.BigDecimal;
import java.util.logging.Logger;

/**
 * Data Seeder - Initialisiert Testdaten beim Anwendungsstart
 * Java Fleet Systems Consulting - Java Web Aufbau Tag 10
 *
 * @author Elyndra Valen
 */
@Singleton
@Startup
public class DataSeeder {

    private static final Logger LOG = Logger.getLogger(DataSeeder.class.getName());

    @Inject
    private ProductService productService;

    @PostConstruct
    public void init() {
        // Nur seeden wenn keine Produkte vorhanden sind
        if (productService.count() == 0) {
            LOG.info("Keine Produkte gefunden - starte Seeding von 22 Produkten...");
            seedProducts();
            LOG.info("Seeding abgeschlossen - 22 Produkte erstellt.");
        } else {
            LOG.info("Produkte bereits vorhanden (" + productService.count() + ") - Seeding übersprungen.");
        }
    }

    private void seedProducts() {
        // Elektronik
        productService.create(new Product(
            "Laptop ProBook 15",
            "Leistungsstarker Business-Laptop mit 15.6 Zoll Display, 16GB RAM, 512GB SSD",
            new BigDecimal("1299.99"),
            25
        ));

        productService.create(new Product(
            "Wireless Maus",
            "Ergonomische kabellose Maus mit 2.4GHz Verbindung",
            new BigDecimal("29.95"),
            150
        ));

        productService.create(new Product(
            "USB-C Hub 7-in-1",
            "Multiport-Adapter mit HDMI, USB-A, SD-Kartenleser",
            new BigDecimal("49.90"),
            80
        ));

        productService.create(new Product(
            "Mechanical Keyboard",
            "Gaming-Tastatur mit RGB-Beleuchtung und Cherry MX Switches",
            new BigDecimal("129.00"),
            45
        ));

        productService.create(new Product(
            "Monitor 27 Zoll 4K",
            "Ultra HD Monitor mit IPS-Panel und 99% sRGB",
            new BigDecimal("449.00"),
            30
        ));

        // Bürobedarf
        productService.create(new Product(
            "Bürostuhl Ergonomic",
            "Höhenverstellbarer Bürostuhl mit Lordosenstütze",
            new BigDecimal("349.00"),
            20
        ));

        productService.create(new Product(
            "Schreibtischlampe LED",
            "Dimmbare LED-Lampe mit Farbtemperaturregelung",
            new BigDecimal("59.95"),
            60
        ));

        productService.create(new Product(
            "Notizbuch A5 Premium",
            "Hochwertiges Notizbuch mit 200 Seiten, liniert",
            new BigDecimal("12.50"),
            200
        ));

        productService.create(new Product(
            "Kugelschreiber Set",
            "5er-Pack hochwertige Kugelschreiber in verschiedenen Farben",
            new BigDecimal("8.99"),
            300
        ));

        productService.create(new Product(
            "Aktenvernichter",
            "Kreuzschnitt-Aktenvernichter für bis zu 10 Blätter",
            new BigDecimal("89.00"),
            15
        ));

        // Software & Lizenzen
        productService.create(new Product(
            "Antivirus Pro Lizenz",
            "Jahresabonnement für umfassenden Virenschutz",
            new BigDecimal("39.99"),
            500
        ));

        productService.create(new Product(
            "Office Suite Basic",
            "Textverarbeitung, Tabellenkalkulation, Präsentationen",
            new BigDecimal("99.00"),
            250
        ));

        productService.create(new Product(
            "Cloud Storage 1TB",
            "Ein Jahr Cloud-Speicher mit Synchronisierung",
            new BigDecimal("69.00"),
            400
        ));

        // Netzwerk
        productService.create(new Product(
            "WLAN Router AC1900",
            "Dual-Band Router mit Gigabit-Ethernet-Ports",
            new BigDecimal("89.99"),
            35
        ));

        productService.create(new Product(
            "Netzwerkkabel Cat6 5m",
            "Hochwertiges Ethernet-Kabel für schnelle Verbindungen",
            new BigDecimal("9.99"),
            500
        ));

        productService.create(new Product(
            "Powerline Adapter Set",
            "Internet über die Steckdose - 2er Set",
            new BigDecimal("79.90"),
            25
        ));

        // Zubehör
        productService.create(new Product(
            "Laptop-Tasche 15.6 Zoll",
            "Gepolsterte Tasche mit Schultergurt und Zubehörfächern",
            new BigDecimal("39.95"),
            75
        ));

        productService.create(new Product(
            "Webcam Full HD",
            "1080p Webcam mit Mikrofon für Videokonferenzen",
            new BigDecimal("69.00"),
            55
        ));

        productService.create(new Product(
            "Headset Bluetooth",
            "Kabelloses Headset mit Noise-Cancelling",
            new BigDecimal("149.00"),
            40
        ));

        productService.create(new Product(
            "Mauspad XL Gaming",
            "Großes Mauspad mit rutschfester Unterseite",
            new BigDecimal("19.99"),
            120
        ));

        productService.create(new Product(
            "USB Stick 64GB",
            "Schneller USB 3.0 Stick mit Metallgehäuse",
            new BigDecimal("14.99"),
            250
        ));

        productService.create(new Product(
            "Externer SSD 1TB",
            "Portable SSD mit USB-C, bis zu 1050 MB/s",
            new BigDecimal("119.00"),
            30
        ));
    }
}
