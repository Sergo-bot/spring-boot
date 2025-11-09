package com.apress.spring;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

/*
@SpringBootApplication
public class SpringBootSimpleApplication {

	public static void main(String[] args) throws IOException {


        SpringApplication app = new SpringApplication(SpringBootSimpleApplication.class);
        app.run(args);



        new SpringApplicationBuilder()
                .sources(SpringBootSimpleApplication.class)
                .run(args);

        SpringApplication.run(SpringBootSimpleApplication.class, args);
    }
}

@Component
class MyComponent {

	 private static final Logger log = LoggerFactory.getLogger(MyComponent.class);

	 @Autowired
	 public MyComponent(ApplicationArguments args) {
		 	//Step. Get if enable argument was passed in the form:  --enable or --enable=true
		 	boolean enable = args.containsOption("enable");
	        if(enable)
	        	log.info("## > You are enable!");

	        //Step. Get argument files in the form:  myfile.txt  or files=["myfile.txt"]  or  enable=true, files=["myfile.txt"]
	        log.info("## > extra args...");
	        List<String> _args = args.getNonOptionArgs();
	        if(!_args.isEmpty())
	        	_args.forEach(file -> log.info(file));
	 }
}
*/

@SpringBootApplication
public class SpringBootSimpleApplication {
    private static final Logger log = LoggerFactory.getLogger
            (SpringBootSimpleApplication.class);
    public static void main(String[] args) throws IOException {
        SpringApplication.run(SpringBootSimpleApplication.class, args);
    }
    @Bean
    String info(){
        return "Just a simple String bean";
    }
    @Autowired
    String info;
    CommandLineRunner myMethod(){
        return args -> {
            log.info("## > CommandLineRunner Implementation...");
            log.info("Accessing the Info bean: " + info);
            for(String arg:args)
                log.info(arg);
        };
    }
}
