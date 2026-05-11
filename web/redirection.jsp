<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String message = (String) session.getAttribute("flashMessage");
    String nextUrl = (String) session.getAttribute("nextUrl");
    
    // safety: if someone hits this URL directly with no flash set, send them home
    if (message == null) {
        response.sendRedirect("index.html");
        return;
    }
    
    // clear the flash so it only shows once
    session.removeAttribute("flashMessage");
    session.removeAttribute("nextUrl");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Redirecting</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    
    <meta http-equiv="refresh" content="3; url=<%= nextUrl %>">

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background-color: #0f7c8c;
            font-family: Arial, sans-serif;
        }

        .container {
            background: #ffffff;
            padding: 40px 60px;
            border-radius: 12px;
            text-align: center;
            width: 320px;
        }

        h2 {
            margin: 0;
            color: #444;
            font-weight: normal;
        }

        .subtext {
            margin-top: 10px;
            color: #666;
            font-size: 14px;
        }

        
        .dots::after {
            content: "";
            animation: dots 1.5s infinite;
        }

        @keyframes dots {
            0%   { content: ""; }
            33%  { content: "."; }
            66%  { content: ".."; }
            100% { content: "..."; }
        }
    </style>
</head>

<body>

    <div class="container">
        <h2><%= message %></h2>
        <p class="subtext dots">Redirecting</p>
    </div>

</body>
</html>
