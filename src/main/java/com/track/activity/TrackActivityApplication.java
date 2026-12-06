package com.track.activity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class TrackActivityApplication {

	public static void main(String[] args) {

		var context = SpringApplication.run(
				TrackActivityApplication.class, args);

		Environment environment = context.getEnvironment();

		String port = environment.getProperty("server.port");
		String awsRegion = environment.getProperty("aws.region");
		String dynamoTable = environment.getProperty(
				"aws.dynamodb.plan-table-name");

		System.out.println("########## Application Started ##########");
		System.out.println("Application Port : " + port);
		System.out.println("AWS Region       : " + awsRegion);
		System.out.println("DynamoDB Table   : " + dynamoTable);
		System.out.println("#########################################");
	}

}
