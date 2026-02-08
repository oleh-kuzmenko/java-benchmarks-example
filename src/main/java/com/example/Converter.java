package com.example;

import java.io.ByteArrayInputStream;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.module.jakarta.xmlbind.JakartaXmlBindAnnotationModule;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;

public class Converter {

    private XmlMapper mapper;

    private JAXBContext jaxbContext;

    public Converter() {
        try {
            jaxbContext = JAXBContext.newInstance(Library.class, Book.class, Price.class);
        } catch (JAXBException e) {
            throw new RuntimeException("Failed to create JAXBContext", e);
        }
        mapper = XmlMapper.builder()
                .addModule(new JakartaXmlBindAnnotationModule())
                .build();
    }

    public Library convertXmlToLibraryUsingJaxb(String xml) throws Exception {
        return (Library) jaxbContext.createUnmarshaller()
                .unmarshal(new ByteArrayInputStream(xml.getBytes()));
    }

    public Library convertXmlToLibraryUsingJackson(String xml) throws Exception {
        return mapper.readValue(xml, Library.class);
    }
}
