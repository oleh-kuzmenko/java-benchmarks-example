package com.example;

import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.profile.GCProfiler;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

public class Main {

    public static void main(String[] args) throws Exception {
        Options options = new OptionsBuilder()
                .include(BenchmarkConverter.class.getSimpleName())
                .timeUnit(TimeUnit.SECONDS)
                .addProfiler(GCProfiler.class)
                .forks(1)
                .build();

        new Runner(options).run();
        
        // var converter = new Converter();
        // var xml = """
        //         <library>
        //             <books>
        //                 <book id="1">
        //                     <title>Effective Java</title>
        //                     <author>Joshua Bloch</author>
        //                     <year>2018</year>
        //                     <price>
        //                         <value>45.00</value>
        //                         <currency>USD</currency>
        //                     </price>
        //                 </book>
        //                 <book id="2">
        //                     <title>Clean Code</title>
        //                     <author>Robert C. Martin</author>
        //                     <year>2008</year>
        //                     <price>
        //                         <value>40.00</value>
        //                         <currency>USD</currency>
        //                     </price>
        //                 </book>
        //             </books>
        //         </library>
        //         """;

        // var libraryJaxb = converter.convertXmlToLibraryUsingJaxb(xml);
        // System.out.println("Library (JAXB): " + libraryJaxb);
        // var libraryJackson = converter.convertXmlToLibraryUsingJackson(xml);
        // System.out.println("Library (Jackson): " + libraryJackson);
    }
}
