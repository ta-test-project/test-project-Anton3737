package com.softserve.academy.repository;

import com.softserve.academy.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UserRepository {

    private static final Logger logger = LoggerFactory.getLogger(UserRepository.class);

    public static List<User> getUsersFromCsv(String fileName) {
        logger.info("Reading all users from CSV file from path: {}", fileName);

        List<User> users = new ArrayList<>();
        String createEmail;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        Objects.requireNonNull(
                                UserRepository.class.getResourceAsStream(fileName)
                        )
                )
        )) {
            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                createEmail = data[1] + System.currentTimeMillis() + "@gmail.com";
                String email = createEmail;
                String name = data[1];
                String password = data[2];

                users.add(new User(email, name, password));
            }
        } catch (Exception e) {
            logger.error("Error, CSV file isn't read and catch exception: ", e);
            throw new RuntimeException("Error reading CSV file", e);
        }
        System.out.println(users);
        return users;
    }


}
