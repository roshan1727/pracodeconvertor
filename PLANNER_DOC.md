# PLANNER_DOC

## CF Path Mapping Plan

{
  ".gitignore": ".gitignore",
  "mvnw": "mvnw",
  "mvnw.cmd": "mvnw.cmd",
  "pom.xml": "pom.xml",
  ".mvn/wrapper/maven-wrapper.properties": ".mvn/wrapper/maven-wrapper.properties",
  "src/main/java/com/example/application1/dao/EMFManager.java": "src/main/java/com/example/application1/dao/EMFManager.java",
  "src/main/java/com/example/application1/dao/PersonDAO.java": "src/main/java/com/example/application1/dao/PersonDAO.java",
  "src/main/java/com/example/application1/dto/ExceptionDto.java": "src/main/java/com/example/application1/dto/ExceptionDto.java",
  "src/main/java/com/example/application1/dto/UserDto.java": "src/main/java/com/example/application1/dto/UserDto.java",
  "src/main/java/com/example/application1/filter/ExceptionHandlerFilter.java": "src/main/java/com/example/application1/filter/ExceptionHandlerFilter.java",
  "src/main/java/com/example/application1/model/Person.java": "src/main/java/com/example/application1/model/Person.java",
  "src/main/java/com/example/application1/servlet/ImageServlet.java": "src/main/java/com/example/application1/servlet/ImageServlet.java",
  "src/main/java/com/example/application1/servlet/ManagementPageServlet.java": "src/main/java/com/example/application1/servlet/ManagementPageServlet.java",
  "src/main/java/com/example/application1/servlet/UserInfoServlet.java": "src/main/java/com/example/application1/servlet/UserInfoServlet.java",
  "src/main/webapp/WEB-INF/web.xml": "src/main/webapp/WEB-INF/web.xml",
  "__cf_adapt__manifest": "manifest.yml",
  "__cf_adapt__procfile": "Procfile",
  "__cf_adapt__mta": "mta.yaml"
}

## Migration Plan

[
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The .gitignore file contains standard ignore patterns for build artifacts, IDE-specific files, and OS-specific files. These patterns are applicable for both SAP Neo and Cloud Foundry environments. No changes are required for migration, as the file already covers Maven, build, and IDE files that are relevant for Java projects in Cloud Foundry. The ignore rules for target, build, and IDE folders remain valid. The file can be copied as-is to the Cloud Foundry project. No additional entries or modifications are needed for Cloud Foundry compatibility."
      },
      {
        "dependencies": []
      }
    ],
    "file": ".gitignore",
    "target": ".gitignore"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The mvnw file is the Maven Wrapper shell script, used to ensure consistent Maven builds across environments. Its content is platform-agnostic and does not reference any SAP Neo-specific paths, APIs, or environment variables. The script checks for Java and Maven installations, downloads the Maven wrapper JAR if missing, and launches Maven. No changes are required for Cloud Foundry migration, as the script is fully compatible and does not require adaptation. It can be copied as-is to the target CF environment. Ensure that the file retains executable permissions after migration. No content transformation is needed."
      },
      {
        "dependencies": [
          {
            "group": "org.apache.maven",
            "artifact": "maven-wrapper",
            "version": "latest",
            "reason": "Required for Maven Wrapper functionality to ensure consistent build execution in Cloud Foundry."
          },
          {
            "group": "jdk",
            "artifact": "java",
            "version": "17",
            "reason": "Cloud Foundry Java buildpacks require Java 17 for compatibility and security."
          }
        ]
      }
    ],
    "file": "mvnw",
    "target": "mvnw"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The mvnw.cmd file is a Windows batch script for Maven Wrapper, used to facilitate Maven builds without requiring Maven to be installed globally. The script contains no SAP Neo\u2013specific logic and is fully compatible with Cloud Foundry environments, as it simply invokes Maven using the wrapper jar. No changes are needed for Cloud Foundry migration. The script checks for JAVA_HOME, downloads the Maven wrapper jar if missing, and executes Maven commands. It does not reference any platform-specific paths or configurations that would require modification. The file can be copied as-is to the Cloud Foundry project. Ensure that the associated Maven wrapper files (.mvn/wrapper/maven-wrapper.jar, .mvn/wrapper/maven-wrapper.properties) are also present in the project for full functionality."
      },
      {
        "dependencies": [
          {
            "group": "org.apache.maven",
            "artifact": "maven-wrapper",
            "version": "latest",
            "reason": "Required for Maven Wrapper functionality invoked by mvnw.cmd"
          },
          {
            "group": "jdk",
            "artifact": "java",
            "version": "17",
            "reason": "JAVA_HOME must point to Java 17 for Cloud Foundry compatibility"
          }
        ]
      }
    ],
    "file": "mvnw.cmd",
    "target": "mvnw.cmd"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The pom.xml file requires several changes for migration from SAP Neo to Cloud Foundry. The Java version must be updated from 1.8 to 17, and the packaging should be reviewed for compatibility with Tomcat 10+ (Jakarta). All javax.* dependencies (such as javax.servlet-api and javax.persistence-api) must be replaced with their jakarta.* equivalents. The neo-java-web-api dependency should be removed, as it is not supported in Cloud Foundry. Consider adding cf-tomcat-bom and Spring Boot dependencies if the application is to be modernized for CF. The Maven WAR plugin configuration may need adjustment for CF deployment. Ensure all dependencies are compatible with Java 17 and Cloud Foundry. Update the build plugins and properties accordingly. Review and update any other dependencies for CF compatibility."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.servlet",
            "artifact": "jakarta.servlet-api",
            "version": "latest",
            "reason": "Replace javax.servlet-api for Tomcat 10+ compatibility"
          },
          {
            "group": "jakarta.persistence",
            "artifact": "jakarta.persistence-api",
            "version": "latest",
            "reason": "Replace javax.persistence-api for Jakarta EE compatibility"
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Ensure Tomcat 10+ compatibility in Cloud Foundry"
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-web",
            "version": "latest",
            "reason": "Recommended for modern Java web applications on Cloud Foundry"
          },
          {
            "group": "org.eclipse.persistence",
            "artifact": "eclipselink",
            "version": "latest",
            "reason": "Ensure compatibility with Jakarta persistence"
          },
          {
            "group": "com.sap.cloud.db.jdbc",
            "artifact": "ngdbc",
            "version": "latest",
            "reason": "SAP HANA JDBC driver for database connectivity"
          },
          {
            "group": "com.fasterxml.jackson.core",
            "artifact": "jackson-databind",
            "version": "latest",
            "reason": "JSON serialization/deserialization"
          }
        ]
      }
    ],
    "file": "pom.xml",
    "target": "pom.xml"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The file .mvn/wrapper/maven-wrapper.properties contains Maven wrapper configuration, specifying the Maven distribution and wrapper JAR URLs. The content is fully compatible with Cloud Foundry environments and does not reference any SAP Neo-specific settings or paths. No changes are required for migration. The file should be copied as-is to the target Cloud Foundry project structure. This ensures that the Maven wrapper will function identically in the new environment, allowing developers to build and package the Java application using the specified Maven version. No updates to URLs, properties, or syntax are necessary."
      },
      {
        "dependencies": [
          {
            "group": "org.apache.maven",
            "artifact": "apache-maven",
            "version": "3.8.5",
            "reason": "Required for Maven build process as specified in the wrapper properties."
          },
          {
            "group": "org.apache.maven.wrapper",
            "artifact": "maven-wrapper",
            "version": "3.1.0",
            "reason": "Ensures Maven wrapper functionality for consistent build execution."
          }
        ]
      }
    ],
    "file": ".mvn/wrapper/maven-wrapper.properties",
    "target": ".mvn/wrapper/maven-wrapper.properties"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The file EMFManager.java uses javax.persistence.* imports, which are not compatible with Java 17 and Tomcat 10+ on Cloud Foundry. All javax.persistence.* imports must be replaced with jakarta.persistence.*. The code should be reviewed to ensure compatibility with Jakarta EE 9+ namespace changes. The Maven build must be configured for Java 17. The persistence unit name and configuration should be validated for Cloud Foundry deployment, possibly requiring changes to persistence.xml or environment-based configuration. Ensure that the application uses the correct JPA provider compatible with Jakarta EE. Test the singleton pattern for thread safety in a cloud environment. Update any related documentation or configuration files as needed."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.persistence",
            "artifact": "jakarta.persistence-api",
            "version": "latest",
            "reason": "Required for replacing javax.persistence imports with jakarta.persistence for Jakarta EE 9+ compatibility."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat-websocket",
            "version": "10+",
            "reason": "Ensures compatibility with Tomcat 10+ runtime on Cloud Foundry."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-data-jpa",
            "version": "latest",
            "reason": "Provides JPA integration and is compatible with Jakarta EE namespaces."
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Ensures Cloud Foundry Tomcat compatibility and dependency management."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/dao/EMFManager.java",
    "target": "src/main/java/com/example/application1/dao/EMFManager.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The PersonDAO.java file uses javax.persistence.* imports, which must be updated to jakarta.persistence.* for compatibility with Java 17 and Tomcat 10+ on Cloud Foundry. All references to javax.persistence in the code should be replaced with jakarta.persistence. Ensure that the EntityManager and transaction handling logic are compatible with the Jakarta EE namespace. Review the EMFManager class to confirm it also uses jakarta.persistence. Update Maven compiler properties to target Java 17. Validate that the persistence provider (e.g., Hibernate) supports Jakarta EE. Test the DAO methods after migration to ensure correct behavior. No other structural changes are needed unless additional Cloud Foundry-specific configuration is required. The file path remains unchanged in the target CF environment."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.persistence",
            "artifact": "jakarta.persistence-api",
            "version": "latest",
            "reason": "Required for replacing javax.persistence with jakarta.persistence for Java 17 and Tomcat 10+ compatibility."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat",
            "version": "10+",
            "reason": "Cloud Foundry uses Tomcat 10+, which requires Jakarta namespace."
          },
          {
            "group": "org.hibernate",
            "artifact": "hibernate-core",
            "version": "latest",
            "reason": "Persistence provider must support Jakarta EE."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-data-jpa",
            "version": "latest",
            "reason": "Recommended for JPA integration and transaction management in Cloud Foundry."
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Ensures compatibility with Cloud Foundry Tomcat runtime."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/dao/PersonDAO.java",
    "target": "src/main/java/com/example/application1/dao/PersonDAO.java"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The file ExceptionDto.java is a simple Java DTO class containing a single String field, standard getter and setter methods, and a constructor. There are no references to any Java EE (javax.*) or Jakarta EE (jakarta.*) APIs, nor any servlet or platform-specific code. The package declaration and class structure are compatible with Cloud Foundry's Java buildpacks and runtime environments. No code changes are required for migration. The file can be copied as-is to the Cloud Foundry project structure."
      },
      {
        "dependencies": [
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter",
            "version": "latest",
            "reason": "Standardize Java application structure for Cloud Foundry deployment."
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Ensure compatibility with Tomcat 10+ runtime on Cloud Foundry."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/dto/ExceptionDto.java",
    "target": "src/main/java/com/example/application1/dto/ExceptionDto.java"
  },
  {
    "action": "copy",
    "planner": [
      {
        "summary": "The file UserDto.java is a simple Java DTO class containing only private fields, constructors, and getter/setter methods. There are no references to any Java EE, servlet, or platform-specific APIs such as javax.* or jakarta.*. The package declaration and class structure are standard and compatible with both SAP Neo and Cloud Foundry environments. No code changes are required for migration. The file can be copied as-is to the Cloud Foundry target. Ensure that the overall project build and runtime environment are configured for Java 17 and Tomcat 10+ as per Cloud Foundry requirements, but this file itself does not require modification."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.platform",
            "artifact": "jakarta.jakartaee-web-api",
            "version": "latest",
            "reason": "Ensures compatibility with Java 17 and Tomcat 10+ runtime in Cloud Foundry, though this DTO does not directly depend on Jakarta EE APIs."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/dto/UserDto.java",
    "target": "src/main/java/com/example/application1/dto/UserDto.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The ExceptionHandlerFilter.java file uses javax.servlet.* imports, which must be updated to jakarta.servlet.* for compatibility with Cloud Foundry's Java 17 and Tomcat 10+ environments. The class should be refactored to replace all javax references with jakarta equivalents. Ensure that the HttpFilter, HttpServletRequest, HttpServletResponse, and FilterChain imports and usages are updated accordingly. Review the ObjectMapper usage and exception handling logic for compatibility, but no changes are needed there. Update Maven compiler properties to target Java 17. Validate that ExceptionDto and other dependencies are compatible with the new environment. Test the filter in the CF runtime to ensure proper error handling and JSON response formatting."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.servlet",
            "artifact": "jakarta.servlet-api",
            "version": "latest",
            "reason": "Required for servlet classes after migration from javax to jakarta namespace."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat",
            "version": "10+",
            "reason": "Cloud Foundry uses Tomcat 10+ which requires jakarta namespace."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-web",
            "version": "latest",
            "reason": "Recommended for servlet-based Java web applications on Cloud Foundry."
          },
          {
            "group": "com.fasterxml.jackson.core",
            "artifact": "jackson-databind",
            "version": "latest",
            "reason": "Used for JSON serialization in the filter."
          },
          {
            "group": "org.apache.httpcomponents",
            "artifact": "httpclient",
            "version": "latest",
            "reason": "Provides HttpStatus constants used in the filter."
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Ensures compatibility with Cloud Foundry Tomcat runtime."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/filter/ExceptionHandlerFilter.java",
    "target": "src/main/java/com/example/application1/filter/ExceptionHandlerFilter.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The Person.java file uses javax.persistence annotations, which must be updated for Cloud Foundry compatibility. Specifically, all javax.* imports should be replaced with jakarta.* equivalents, as Tomcat 10+ and Java 17 require Jakarta EE namespaces. The @Entity, @Table, @Id, and @GeneratedValue annotations should be imported from jakarta.persistence. The code should be reviewed to ensure no deprecated APIs are used and that it is compatible with Java 17. Update Maven compiler properties to target Java 17. Ensure the build process uses Maven and that the application is packaged as a WAR or JAR for deployment to Cloud Foundry. No business logic changes are needed, only namespace and build adjustments."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.persistence",
            "artifact": "jakarta.persistence-api",
            "version": "latest",
            "reason": "Required for replacing javax.persistence annotations with jakarta.persistence for Tomcat 10+ compatibility."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "cf-tomcat-bom",
            "version": "latest",
            "reason": "Ensures compatibility with Cloud Foundry's Tomcat runtime environment."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-data-jpa",
            "version": "latest",
            "reason": "Provides JPA support and integration for Java applications on Cloud Foundry."
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-web",
            "version": "latest",
            "reason": "Required for web application support and deployment on Cloud Foundry."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/model/Person.java",
    "target": "src/main/java/com/example/application1/model/Person.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The file uses SAP Neo-specific APIs such as com.sap.core.connectivity.api.authentication.AuthenticationHeader, AuthenticationHeaderProvider, and ConnectivityConfiguration, which are not available in Cloud Foundry. These must be replaced with the Cloud Foundry Connectivity and Destination service APIs. All javax.* imports (e.g., javax.servlet.*, javax.naming.*) must be migrated to their jakarta.* equivalents to be compatible with Tomcat 10+ and Java 17. The JNDI lookups for connectivity resources (InitialContext, ctx.lookup) must be refactored to use the Cloud Foundry environment variable/service binding approach. The servlet code should be reviewed for compatibility with the new APIs, and exception handling may need to be updated. Ensure that the destination name and access pattern are compatible with the Destination service in CF. Update Maven dependencies to include the SAP Cloud SDK and Jakarta EE APIs. Test the refactored servlet thoroughly in the CF environment."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.platform",
            "artifact": "jakarta.jakartaee-web-api",
            "version": "latest",
            "reason": "Required for servlet and JNDI APIs (replaces javax.* with jakarta.*)."
          },
          {
            "group": "com.sap.cloud.sdk",
            "artifact": "sdk-connectivity",
            "version": "latest",
            "reason": "Provides Cloud Foundry-compatible connectivity and destination APIs."
          },
          {
            "group": "org.apache.httpcomponents.client5",
            "artifact": "httpclient5",
            "version": "latest",
            "reason": "HTTP client for outbound calls, compatible with Java 17."
          },
          {
            "group": "org.slf4j",
            "artifact": "slf4j-api",
            "version": "latest",
            "reason": "Logging framework used in the servlet."
          },
          {
            "group": "org.apache.tomcat.embed",
            "artifact": "tomcat-embed-core",
            "version": "10.1.0+",
            "reason": "Ensures compatibility with Jakarta EE (Servlet 5+)."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/servlet/ImageServlet.java",
    "target": "src/main/java/com/example/application1/servlet/ImageServlet.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The servlet code uses javax.* imports, which must be replaced with jakarta.* for compatibility with Tomcat 10+ and Java 17 in Cloud Foundry. All servlet-related imports and annotations (e.g., javax.servlet.*, javax.servlet.annotation.MultipartConfig) need updating to their Jakarta equivalents. The code relies on SAP Neo-specific JNDI lookups (InitialContext, java:comp/env) for ConnectivityConfiguration and AuthenticationHeaderProvider, which must be refactored to use Cloud Foundry's destination service via environment variables or the SAP Java Connectivity (JCo) library. The servlet initialization and resource lookup logic must be adapted to CF's service binding model. Ensure the Maven build is set to Java 17, and update the pom.xml with the necessary dependencies for Jakarta EE, Tomcat 10+, and SAP Cloud SDK. Review and refactor any SAP-specific APIs to use their CF-compatible versions. Test multipart handling and HTTP client usage for compatibility with the new runtime."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.servlet",
            "artifact": "jakarta.servlet-api",
            "version": "latest",
            "reason": "Required for servlet classes and annotations, replacing javax.servlet.*"
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat-embed-core",
            "version": "latest",
            "reason": "Tomcat 10+ runtime for Cloud Foundry deployment"
          },
          {
            "group": "org.apache.httpcomponents",
            "artifact": "httpclient",
            "version": "latest",
            "reason": "Used for HTTP client operations in the servlet"
          },
          {
            "group": "com.fasterxml.jackson.core",
            "artifact": "jackson-databind",
            "version": "latest",
            "reason": "JSON serialization/deserialization"
          },
          {
            "group": "org.slf4j",
            "artifact": "slf4j-api",
            "version": "latest",
            "reason": "Logging"
          },
          {
            "group": "com.sap.cloud.sdk",
            "artifact": "cloud-sdk-connectivity",
            "version": "latest",
            "reason": "SAP Cloud SDK for destination service and connectivity in CF"
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/servlet/ManagementPageServlet.java",
    "target": "src/main/java/com/example/application1/servlet/ManagementPageServlet.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The servlet uses javax.servlet APIs, which must be migrated to jakarta.servlet.* for compatibility with Java 17 and Tomcat 10+ on Cloud Foundry. All imports from javax.servlet.* should be updated to jakarta.servlet.*. Additionally, review the use of SAP-specific user management APIs (com.sap.security.um.*), as these may not be available in Cloud Foundry; consider replacing them with XSUAA or another Cloud Foundry-compatible authentication mechanism. Ensure that logging remains compatible (SLF4J is fine). Update Maven compiler properties to Java 17. Test the servlet thoroughly in the new environment to ensure user principal and attribute retrieval works as expected."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.servlet",
            "artifact": "jakarta.servlet-api",
            "version": "latest",
            "reason": "Required for servlet support on Tomcat 10+ (Cloud Foundry)."
          },
          {
            "group": "org.slf4j",
            "artifact": "slf4j-api",
            "version": "latest",
            "reason": "Logging support."
          },
          {
            "group": "com.fasterxml.jackson.core",
            "artifact": "jackson-databind",
            "version": "latest",
            "reason": "JSON serialization of UserDto."
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat-catalina",
            "version": "10+",
            "reason": "Servlet container for Cloud Foundry deployment."
          },
          {
            "group": "com.sap.cloud.security",
            "artifact": "java-security",
            "version": "latest",
            "reason": "To replace SAP Neo user management APIs with Cloud Foundry XSUAA integration."
          }
        ]
      }
    ],
    "file": "src/main/java/com/example/application1/servlet/UserInfoServlet.java",
    "target": "src/main/java/com/example/application1/servlet/UserInfoServlet.java"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The web.xml file requires transformation for Cloud Foundry migration. All servlet, filter, and resource references using javax.* must be updated to jakarta.* namespaces to be compatible with Tomcat 10+ and Java 17. Resource references for SAP-specific classes (e.g., com.sap.core.connectivity.api.*) must be replaced with Cloud Foundry service bindings and environment variable lookups. Security constraints and login-config should be reviewed and adapted to use XSUAA or approuter-based authentication, as FORM authentication is not supported natively in CF. Any hardcoded JNDI resource references (e.g., jdbc/application1) must be mapped to CF service bindings, typically via environment variables or Spring Boot configuration. Ensure all servlet and filter class references are compatible with the Jakarta EE 9+ API. Remove or adapt any SAP Neo-specific configuration elements. Test the deployment on Tomcat 10+ with Java 17 to validate all changes."
      },
      {
        "dependencies": [
          {
            "group": "jakarta.platform",
            "artifact": "jakarta.jakartaee-web-api",
            "version": "latest",
            "reason": "Required for Tomcat 10+ and Java 17 compatibility; replaces javax.* with jakarta.*"
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-java-client",
            "version": "latest",
            "reason": "For interacting with Cloud Foundry environment and service bindings"
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-web",
            "version": "latest",
            "reason": "Recommended for servlet-based applications on Cloud Foundry"
          },
          {
            "group": "org.springframework.boot",
            "artifact": "spring-boot-starter-security",
            "version": "latest",
            "reason": "To implement authentication and authorization compatible with Cloud Foundry"
          },
          {
            "group": "com.sap.cloud.security",
            "artifact": "xsuaa-spring-boot-starter",
            "version": "latest",
            "reason": "For SAP BTP XSUAA authentication integration"
          },
          {
            "group": "org.apache.tomcat",
            "artifact": "tomcat-embed-jasper",
            "version": "latest",
            "reason": "For JSP/Servlet support on Tomcat 10+"
          }
        ]
      }
    ],
    "file": "src/main/webapp/WEB-INF/web.xml",
    "target": "src/main/webapp/WEB-INF/web.xml"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The __cf_adapt__manifest file from SAP Neo must be transformed into a valid manifest.yml for Cloud Foundry deployment. This involves creating or updating the manifest.yml to define the application name, memory, disk quota, buildpack (e.g., java_buildpack for Java apps), and environment variables as required by Cloud Foundry. Ensure that the manifest.yml reflects the correct path to the application artifact (e.g., JAR or WAR file) and includes any necessary service bindings (such as databases or XSUAA for authentication). Remove any Neo-specific configuration and adapt to Cloud Foundry conventions. Validate the YAML syntax and ensure compatibility with the target runtime. Review and update application properties to match Cloud Foundry requirements. Document any custom environment variables or service dependencies."
      },
      {
        "dependencies": [
          {
            "group": "org.cloudfoundry",
            "artifact": "java-buildpack",
            "version": "latest",
            "reason": "Required for deploying Java applications on Cloud Foundry."
          },
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-cli",
            "version": "latest",
            "reason": "Needed for pushing and managing the application on Cloud Foundry."
          }
        ]
      }
    ],
    "file": "__cf_adapt__manifest",
    "target": "manifest.yml"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The file '__cf_adapt__procfile' is a Neo-specific adaptation file and its content is not directly usable in Cloud Foundry. Since the file snippet is empty, the migration requires generating a new 'Procfile' suitable for Cloud Foundry deployment. The new 'Procfile' should specify the correct command to launch the Java application, typically using 'java -jar <your-app>.jar' or the appropriate startup command for the packaged artifact. Ensure the command aligns with the build output and any required environment variables for Cloud Foundry. Review the build process to confirm the artifact name and adjust the Procfile accordingly. Validate that the Procfile is placed at the root of the project as per Cloud Foundry conventions. Test the deployment to ensure the application starts as expected using the new Procfile."
      },
      {
        "dependencies": [
          {
            "group": "org.cloudfoundry",
            "artifact": "cf-java-buildpack",
            "version": "latest",
            "reason": "Required for running Java applications on Cloud Foundry and interpreting the Procfile."
          }
        ]
      }
    ],
    "file": "__cf_adapt__procfile",
    "target": "Procfile"
  },
  {
    "action": "transform",
    "planner": [
      {
        "summary": "The file '__cf_adapt__mta' is a Neo-specific adaptation file and is being migrated to 'mta.yaml' for Cloud Foundry. Since the snippet is empty, the migration requires generating or updating the 'mta.yaml' to define all modules, resources, and dependencies for Cloud Foundry deployment. This includes specifying Java and HTML5 modules, buildpacks, environment variables, and service bindings (such as XSUAA, destinations, or HDI containers if used). Ensure the 'mta.yaml' structure follows Cloud Foundry MTA standards, referencing the correct paths and module types. Validate that all module names, paths, and parameters are consistent with the new CF project structure. Remove any Neo-specific configuration or references. Test the generated 'mta.yaml' with 'mbt build' and 'cf deploy' to ensure successful deployment."
      },
      {
        "dependencies": [
          {
            "group": "com.sap.cloud",
            "artifact": "cf-java-buildpack",
            "version": "latest",
            "reason": "Required for deploying Java applications on Cloud Foundry."
          },
          {
            "group": "@ui5",
            "artifact": "cli",
            "version": "latest",
            "reason": "Required for building and deploying UI5 modules in Cloud Foundry."
          },
          {
            "group": "sap",
            "artifact": "xsuaa",
            "version": "latest",
            "reason": "Needed if application uses SAP Authorization and Trust Management service."
          }
        ]
      }
    ],
    "file": "__cf_adapt__mta",
    "target": "mta.yaml"
  }
]