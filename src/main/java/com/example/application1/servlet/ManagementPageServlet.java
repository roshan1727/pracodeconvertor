package com.example.application1.servlet;

import com.example.application1.dao.PersonDAO;
import com.example.application1.model.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sap.cloud.sdk.cloudplatform.connectivity.DestinationAccessor;
import com.sap.cloud.sdk.cloudplatform.connectivity.HttpDestination;
import com.sap.cloud.sdk.cloudplatform.connectivity.exception.DestinationNotFoundException;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@MultipartConfig
public class ManagementPageServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(ManagementPageServlet.class);
    private static final String DESTINATION_NAME = "application2-destination";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PersonDAO personDAO = new PersonDAO();
        List<Person> personnel = personDAO.findAll();
        String personnelJson = new ObjectMapper().writeValueAsString(personnel);
        response.setContentType("application/json");
        response.getWriter().print(personnelJson);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            doDelete(request, response);
            return;
        }
        String fname = request.getParameter("fname");
        String lname = request.getParameter("lname");
        Person person = new Person();
        person.setFirstName(fname);
        person.setLastName(lname);
        Part file = request.getPart("file");

        if (file != null && file.getSize() > 0) {
            try {
                HttpDestination destination = DestinationAccessor.getDestination(DESTINATION_NAME).asHttp();
                String requestUrl = destination.getUri().toString() + "/api/documents";
                try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
                    URIBuilder builder = new URIBuilder(requestUrl);
                    builder.setParameter("caller", "external");
                    builder.setParameter("fileName", file.getSubmittedFileName());
                    URI uri = builder.build();

                    HttpPost httpPost = new HttpPost(uri);
                    // Forward authentication token if approuter is configured
                    String authHeader = request.getHeader("Authorization");
                    if (authHeader != null) {
                        httpPost.addHeader("Authorization", authHeader);
                    }
                    HttpEntity httpEntity = MultipartEntityBuilder.create().addBinaryBody("file", file.getInputStream()).build();
                    httpPost.setEntity(httpEntity);
                    String documentId = httpClient.execute(httpPost, new BasicResponseHandler()).replaceAll("^\"|\\n$", "");
                    person.setImageId(documentId);
                }
            } catch (DestinationNotFoundException e) {
                LOGGER.error("Destination not found: {}", DESTINATION_NAME, e);
                throw new ServletException("Destination not found.", e);
            } catch (IOException | URISyntaxException e) {
                LOGGER.error("Error connecting to Document Storage application: {}", e.getMessage(), e);
                throw new ServletException(e);
            }
        }
        PersonDAO personDAO = new PersonDAO();
        personDAO.save(person);
        response.setStatus(HttpServletResponse.SC_CREATED);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String personId = request.getParameter("personId");
        long id;
        try {
            id = Long.parseLong(personId);
        } catch (NumberFormatException e) {
            LOGGER.error("Invalid personId: {}", personId);
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid personId");
            return;
        }
        PersonDAO personDAO = new PersonDAO();
        Person person = personDAO.findById(id);
        String imageId = person != null ? person.getImageId() : null;
        if (imageId != null) {
            try {
                HttpDestination destination = DestinationAccessor.getDestination(DESTINATION_NAME).asHttp();
                String requestUrl = destination.getUri().toString() + "/api/documents";
                try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
                    URIBuilder builder = new URIBuilder(requestUrl);
                    builder.setParameter("action", "delete");
                    builder.setParameter("caller", "external");
                    builder.setParameter("documentId", imageId);
                    URI uri = builder.build();
                    HttpPost httpPost = new HttpPost(uri);
                    String authHeader = request.getHeader("Authorization");
                    if (authHeader != null) {
                        httpPost.addHeader("Authorization", authHeader);
                    }
                    httpClient.execute(httpPost, new BasicResponseHandler());
                }
            } catch (DestinationNotFoundException e) {
                LOGGER.error("Destination not found: {}", DESTINATION_NAME, e);
                throw new ServletException("Destination not found.", e);
            } catch (IOException | URISyntaxException e) {
                LOGGER.error("Error connecting to Document Storage application: {}", e.getMessage(), e);
                throw new ServletException(e);
            }
        }
        personDAO.delete(id);
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}