package org.digitalmoney.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({JwtAuthConverter.class})
public class JwtConverterAutoConfiguration {
}