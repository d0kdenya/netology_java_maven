package com.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String xmlFile = "data.xml";
        String outputJson = "data.json";

        List<Employee> employees = parseXML(xmlFile);

        String json = listToJson(employees);

        writeString(outputJson, json);

        System.out.println("Создан файл " + outputJson);
    }

    public static List<Employee> parseXML(String fileName) {
        List<Employee> list = new ArrayList<>();
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File(fileName));
            doc.getDocumentElement().normalize();

            NodeList nodes = doc.getElementsByTagName("employee");
            for (int i = 0; i < nodes.getLength(); i++) {
                Node node = nodes.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element e = (Element) node;
                    long id = Long.parseLong(e.getElementsByTagName("id").item(0).getTextContent());
                    String fn = e.getElementsByTagName("firstName").item(0).getTextContent();
                    String ln = e.getElementsByTagName("lastName").item(0).getTextContent();
                    String country = e.getElementsByTagName("country").item(0).getTextContent();
                    int age = Integer.parseInt(e.getElementsByTagName("age").item(0).getTextContent());

                    list.add(new Employee(id, fn, ln, country, age));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public static <T> String listToJson(List<T> list) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Type type = new TypeToken<List<T>>() {}.getType();
        return gson.toJson(list, type);
    }

    public static void writeString(String fileName, String data) {
        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write(data);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
