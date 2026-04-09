<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Hello World</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; padding: 60px; background: #f0f4f8; }
        h1   { color: #2d3748; font-size: 3rem; }
        p    { color: #4a5568; font-size: 1.2rem; }
        a    { display: inline-block; margin-top: 20px; padding: 12px 28px;
               background: #4299e1; color: white; border-radius: 8px; text-decoration: none; font-weight: bold; }
        a:hover { background: #2b6cb0; }
        .box { background: white; padding: 40px; border-radius: 12px;
               box-shadow: 0 4px 12px rgba(0,0,0,0.1); display: inline-block; }
    </style>
</head>
<body>
    <div class="box">
        <h1>&#128075; Hello, World!</h1>
        <p>Maven WAR &mdash; Java <%= System.getProperty("java.version") %></p>
        <a href="hello">Go to Servlet &rarr;</a>
    </div>
</body>
</html>
