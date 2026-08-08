package com.appoint.adapters.config

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.PropertyNamingStrategy
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.web.servlet.config.annotation.CorsRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Configuration
class WebConfig : WebMvcConfigurer {

    val dateTimeFormat = "yyyy-MM-dd HH:mm:ss"
    val dateFormat = "yyyy-MM-dd"

    @Bean
    @Primary
    fun objectMapper(): ObjectMapper =
        createObjectMapper(PropertyNamingStrategies.SNAKE_CASE, true)

    @Bean
    fun objectMapperUpperCamelCase(): ObjectMapper =
        createObjectMapper(PropertyNamingStrategies.UPPER_CAMEL_CASE)

    @Bean
    fun objectMapperLowerCamelCase(): ObjectMapper =
        createObjectMapper(PropertyNamingStrategies.LOWER_CAMEL_CASE)

//    TODO - Removido momentaneamente.
//    override fun configureMessageConverters(converters: MutableList<HttpMessageConverter<*>>) {
//        converters.add(MappingJackson2HttpMessageConverter(objectMapper()))
//        converters.add(ResourceHttpMessageConverter())
//    }
//
//    override fun configureMessageConverters(converters: MutableList<HttpMessageConverter<*>>) {
//        converters.add(ResourceHttpMessageConverter())
//    }

    @Bean
    fun corsConfigurer(): WebMvcConfigurer {
        return object : WebMvcConfigurer {
            override fun addCorsMappings(registry: CorsRegistry) {
                registry.addMapping("/**")
                    .allowedOrigins("*")  // Se quiser liberar só o Swagger, use "http://api.appoint.com"
                    .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                    .allowedHeaders("*")
            }
        }
    }

    private fun createObjectMapper(
        namingStrategy: PropertyNamingStrategy,
        indentOutput: Boolean = false
    ): ObjectMapper {
        val module = JavaTimeModule().apply {
            addSerializer(
                LocalDate::class.java,
                LocalDateSerializer(DateTimeFormatter.ofPattern(dateFormat))
            )

            addSerializer(
                LocalDateTime::class.java,
                LocalDateTimeSerializer(DateTimeFormatter.ofPattern(dateTimeFormat))
            )
        }

        return ObjectMapper()
            .registerModule(module)
            .setPropertyNamingStrategy(namingStrategy)
            .setDateFormat(SimpleDateFormat(dateFormat))
            .configure(SerializationFeature.INDENT_OUTPUT, indentOutput)
    }
}
