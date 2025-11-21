package org.example;

import com.google.gson.Gson;
import org.example.dao.TuvungDAO;
import org.example.model.Tuvung;

import static spark.Spark.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // SET PORT
        port(getPort());
        options("/*",
                (req, res) -> {
                    String requestHeaders = req.headers("Access-Control-Request-Headers");
                    if (requestHeaders != null) {
                        res.header("Access-Control-Allow-Headers", requestHeaders);
                    }

                    String requestMethod = req.headers("Access-Control-Request-Method");
                    if (requestMethod != null) {
                        res.header("Access-Control-Allow-Methods", requestMethod);
                    }

                    return "OK";
                });

        before((req, res) -> {
            res.header("Access-Control-Allow-Origin", "*");
            res.header("Access-Control-Allow-Credentials", "true");
            res.header("Access-Control-Allow-Headers", "*");
            res.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
        });

        before((req, res) -> {
            res.header("Access-Control-Allow-Origin", "*");
            res.header("Access-Control-Allow-Credentials", "true");
        });


        before((request, response) -> {
            response.header("Access-Control-Allow-Origin", "*");
            response.header("Access-Control-Allow-Headers", "*");
            response.header("Access-Control-Allow-Methods", "*");
        });
        // START SPARK SERVER
        init();
        awaitInitialization();

        // TEST
        get("/test", (req, res) -> "Backend OK!");

        get("/tuvung", (req, res) -> {
            res.type("application/json");
            try {
                Connection conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/vocabularylearningapp?useSSL=false&serverTimezone=UTC",
                        "root",
                        ""
                );
                TuvungDAO dao = new TuvungDAO(conn);
                List<Tuvung> list = dao.getAll();
                conn.close();

                return new Gson().toJson(list);
            } catch (Exception e) {
                e.printStackTrace();
                res.status(500);
                return "{\"error\":\"Server error\"}";
            }
        });

    }

    public static int getPort() {
        String port = System.getenv("PORT");
        if (port != null) return Integer.parseInt(port);
        return 8080;
    }
}
