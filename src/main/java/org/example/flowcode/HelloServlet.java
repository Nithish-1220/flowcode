package org.example.flowcode;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/userjava")
@MultipartConfig
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        response.setContentType("text/plain");

        Part filePart = request.getPart("javaFile");

        if (filePart == null) {
            response.getWriter().write("No file received");
            return;
        }

        String fileName = filePart.getSubmittedFileName();
        long size = filePart.getSize();

        response.getWriter().println("File uploaded successfully");
        response.getWriter().println("File name: " + fileName);
        response.getWriter().println("Size: " + size + " bytes");

        // 🔜 Next step: read content & parse using JavaParser
    }

    public void destroy() {
    }
}