package com.ffucks;

import io.helidon.http.Status;
import io.helidon.webserver.http.Handler;
import io.helidon.webserver.http.ServerRequest;
import io.helidon.webserver.http.ServerResponse;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    private final List<User> users = new ArrayList<>();

    public Handler getUsers() {
        return (req, res) -> res.send(users);
    }

    public Handler createUser() {
        return (req, res) -> {
            User user = req.content().as(User.class);
            users.add(user);

            res.status(Status.CREATED_201);
            res.send(user);
        };
    }
}
