package com.example;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

@State(Scope.Thread)
public class BenchmarkConverter {
    
    private String xml;
    private Converter converter = new Converter();

    @Setup
    public void setup() {
        xml = """
                <library>
                    <books>
                        <book id="1">
                            <title>Effective Java</title>
                            <author>Joshua Bloch</author>
                            <year>2018</year>
                            <price>
                                <value>45.00</value>
                                <currency>USD</currency>
                            </price>
                        </book>
                        <book id="2">
                            <title>Clean Code</title>
                            <author>Robert C. Martin</author>
                            <year>2008</year>
                            <price>
                                <value>40.00</value>
                                <currency>USD</currency>
                            </price>
                        </book>
                    </books>
                </library>
                """;
    }

    @Benchmark
    public Library benchmarkJaxb() throws Exception {
        return converter.convertXmlToLibraryUsingJaxb(xml);
    }

    @Benchmark
    public Library benchmarkJackson() throws Exception {
        return converter.convertXmlToLibraryUsingJackson(xml);
    }
}
