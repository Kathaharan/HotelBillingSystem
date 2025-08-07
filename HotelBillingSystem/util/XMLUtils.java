package util;

import model.MenuItem;
import model.Order;
import model.OrderItem;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.*;
import javax.xml.transform.stream.*;
import java.io.File;
import java.util.*;

public class XMLUtils {
    public static Map<String, MenuItem> loadMenu(String filename) {
        Map<String, MenuItem> menu = new LinkedHashMap<>();
        try {
            File file = new File(filename);
            if (!file.exists()) return menu;

            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file);
            NodeList items = doc.getElementsByTagName("item");

            for (int i = 0; i < items.getLength(); i++) {
                Element el = (Element) items.item(i);
                String name = el.getElementsByTagName("name").item(0).getTextContent();
                int price = Integer.parseInt(el.getElementsByTagName("price").item(0).getTextContent());
                menu.put(name.toLowerCase(), new MenuItem(name, price));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return menu;
    }

    public static void saveMenu(String filename, Map<String, MenuItem> menu) {
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.newDocument();
            Element root = doc.createElement("menu");
            doc.appendChild(root);

            for (MenuItem item : menu.values()) {
                Element itemEl = doc.createElement("item");

                Element nameEl = doc.createElement("name");
                nameEl.appendChild(doc.createTextNode(item.getName()));
                itemEl.appendChild(nameEl);

                Element priceEl = doc.createElement("price");
                priceEl.appendChild(doc.createTextNode(String.valueOf(item.getPrice())));
                itemEl.appendChild(priceEl);

                root.appendChild(itemEl);
            }

            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.transform(new DOMSource(doc), new StreamResult(new File(filename)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveOrder(String filename, Order order, double discountPercent) {
        try {
            File file = new File(filename);
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc;
            Element root;

            if (file.exists()) {
                doc = builder.parse(file);
                root = doc.getDocumentElement();
            } else {
                doc = builder.newDocument();
                root = doc.createElement("orders");
                doc.appendChild(root);
            }

            Element orderEl = doc.createElement("order");

            for (OrderItem item : order.getItems()) {
                Element itemEl = doc.createElement("item");

                Element nameEl = doc.createElement("name");
                nameEl.appendChild(doc.createTextNode(item.getItem().getName()));
                itemEl.appendChild(nameEl);

                Element quantityEl = doc.createElement("quantity");
                quantityEl.appendChild(doc.createTextNode(String.valueOf(item.getQuantity())));
                itemEl.appendChild(quantityEl);

                Element totalEl = doc.createElement("total");
                totalEl.appendChild(doc.createTextNode(String.valueOf(item.getTotalPrice())));
                itemEl.appendChild(totalEl);

                orderEl.appendChild(itemEl);
            }

            int total = order.getTotal();
            Element totalEl = doc.createElement("grandTotal");
            totalEl.appendChild(doc.createTextNode(String.valueOf(total)));
            orderEl.appendChild(totalEl);

            if (total >= 500) {
                Element discount = doc.createElement("discount");
                discount.appendChild(doc.createTextNode(String.valueOf((int) discountPercent)));
                orderEl.appendChild(discount);
            }

            root.appendChild(orderEl);
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.transform(new DOMSource(doc), new StreamResult(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

