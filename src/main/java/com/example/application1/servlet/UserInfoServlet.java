package com.example.application1.servlet;

import com.example.application1.dto.UserDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sap.cloud.security.token.SecurityContext;
import com.sap.cloud.security.token.Token;
import com.sap.cloud.security.token.TokenClaims;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for retrieving authenticated user information in Cloud Foundry (XSUAA).
 */
public class UserInfoServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserInfoServlet.class);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Token token = SecurityContext.getToken();
            if (token == null) {
                LOGGER.error("No authentication token found in SecurityContext.");
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().println("User not authenticated.");
                return;
            }

            String firstName = token.getClaimAsString(TokenClaims.GIVEN_NAME);
            String lastName = token.getClaimAsString(TokenClaims.FAMILY_NAME);
            String email = token.getClaimAsString(TokenClaims.EMAIL);

            String username = (firstName != null && lastName != null)
                    ? firstName + " " + lastName
                    : token.getPrincipal().getName();

            UserDto userDto = new UserDto(username, email);
            String userDtoJson = new ObjectMapper().writeValueAsString(userDto);

            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().print(userDtoJson);
        } catch (Exception e) {
            LOGGER.error("Exception occurred: {}", e.getMessage(), e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().println("Error retrieving user info.");
        }
    }
}