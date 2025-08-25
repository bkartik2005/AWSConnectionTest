package org.example.awsconnectiontest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;

@SpringBootApplication
public class AwsConnectionTestApplication {

    public static void main(String[] args) {
        SecretsManagerClient client = SecretsManagerClient.builder()
                .region(Region.of("us-west-2")) // Ensure this matches your secret's region
                .build();

        String secretName = "test/biztech/SystemConfig";
        GetSecretValueRequest request = GetSecretValueRequest.builder()
                .secretId(secretName)
                .build();

        String secretValue = client.getSecretValue(request).secretString();
        System.out.println(secretValue);
        SpringApplication.run(AwsConnectionTestApplication.class, args);
    }

}
