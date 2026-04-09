package com.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "HelloServlet", urlPatterns = {"/hello", "/"})
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Java 17 text block
        String html = """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <title>Hello World</title>
                    <style>
                        body { font-family: Arial, sans-serif; text-align: center; padding: 60px; background: #f0f4f8; }
                        h1   { color: #2d3748; font-size: 3rem; }
                        p    { color: #4a5568; font-size: 1.2rem; }
                        .box { background: white; padding: 40px; border-radius: 12px;
                               box-shadow: 0 4px 12px rgba(0,0,0,0.1); display: inline-block; }
                    </style>
                </head>
                <body>
                    <div class="box">
                        <h1>&#128075; Hello, World!</h1>
                        <p>Maven WAR Project &mdash; Java %s</p>
                        <p>Deployed on: <strong>%s</strong></p>
                    </div>
                </body>
                </html>
                """.formatted(
                        System.getProperty("java.version"),
                        request.getServerName() + ":" + request.getServerPort()
                );

        try (PrintWriter out = response.getWriter()) {
            out.println(html);
        }
    }
}
