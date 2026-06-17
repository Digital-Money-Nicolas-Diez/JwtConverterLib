package org.digitalmoney.jwt;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({JwtAuthConverter.class})
public class JwtConverterAutoConfiguration {
}