package com.example.application1.servlet;

import com.sap.cloud.sdk.cloudplatform.connectivity.DestinationAccessor;
import com.sap.cloud.sdk.cloudplatform.connectivity.HttpDestination;
import com.sap.cloud.sdk.cloudplatform.connectivity.exception.DestinationNotFoundException;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.net.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;

/**
 * Servlet for retrieving images from a backend system using SAP BTP Destination service in Cloud Foundry.
 */
public class ImageServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(ImageServlet.class);
    private static final String DESTINATION_NAME = "application2-destination";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String documentId = request.getParameter("documentId");
        if (documentId == null || documentId.isBlank()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing required parameter: documentId");
            return;
        }

        HttpDestination destination;
        try {
            destination = DestinationAccessor.getDestination(DESTINATION_NAME).asHttp();
        } catch (DestinationNotFoundException e) {
            LOGGER.error("Destination '{}' not found.", DESTINATION_NAME, e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Destination to application2 not found.");
            return;
        }

        String baseUrl = destination.getUri().toString();
        String requestUrl = baseUrl.endsWith("/") ? baseUrl + "api/documents" : baseUrl + "/api/documents";

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            URI uri = new URIBuilder(requestUrl)
                    .addParameter("documentId", documentId)
                    .build();

            HttpGet httpGet = new HttpGet(uri);
            // Add authentication headers if required by the destination
            destination.getHeaders().forEach(httpGet::addHeader);

            httpClient.execute(httpGet, httpResponse -> {
                int status = httpResponse.getCode();
                if (status != HttpServletResponse.SC_OK) {
                    LOGGER.error("Backend returned status code: {}", status);
                    response.sendError(HttpServletResponse.SC_BAD_GATEWAY, "Backend returned status code: " + status);
                    return null;
                }
                InputStream inputStream = httpResponse.getEntity().getContent();
                ServletOutputStream outputStream = response.getOutputStream();
                copyContent(inputStream, outputStream);
                return null;
            });
        } catch (URISyntaxException e) {
            LOGGER.error("Invalid URI syntax: {}", e.getMessage(), e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Invalid URI syntax.");
        } catch (IOException e) {
            LOGGER.error("IO error occurred: {}", e.getMessage(), e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "IO error occurred.");
        }
    }

    private void copyContent(InputStream is, OutputStream os) throws IOException {
        try (BufferedInputStream bis = new BufferedInputStream(is); BufferedOutputStream bos = new BufferedOutputStream(os)) {
            byte[] buffer = new byte[4096];
            int count;
            while ((count = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, count);
            }
            bos.flush();
        }
    }
}