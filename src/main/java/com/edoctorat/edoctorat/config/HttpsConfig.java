package com.edoctorat.edoctorat.config;

import org.apache.catalina.connector.Connector;
import org.apache.tomcat.util.descriptor.web.SecurityCollection;
import org.apache.tomcat.util.descriptor.web.SecurityConstraint;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("https")
public class HttpsConfig {

    @Bean
    public TomcatServletWebServerFactory tomcat(
        @Value("${server.http.port}") int httpPort,
        @Value("${server.port}") int httpsPort) {
        TomcatServletWebServerFactory factory = new TomcatServletWebServerFactory();
        Connector connector = new Connector(TomcatServletWebServerFactory.DEFAULT_PROTOCOL);
        connector.setPort(httpPort);
        connector.setRedirectPort(httpsPort);
        factory.addAdditionalConnectors(connector);

        factory.addContextCustomizers(context -> {
            SecurityCollection paths = new SecurityCollection();
            paths.addPattern("/*");
            SecurityConstraint constraint = new SecurityConstraint();
            constraint.setUserConstraint("CONFIDENTIAL");
            constraint.addCollection(paths);
            context.addConstraint(constraint);
        });
        return factory;
    }
}
