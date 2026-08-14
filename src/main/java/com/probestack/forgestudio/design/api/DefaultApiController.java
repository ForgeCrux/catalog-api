package com.probestack.forgestudio.design.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.constraints.*;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.DefaultService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-14T12:21:57.856233252Z[GMT]")
@Controller
@RequestMapping("${openapi.catalog.base-path:}")
public class DefaultApiController implements DefaultApi {

    private static final Logger log = LoggerFactory.getLogger(DefaultApiController.class);

    private final DefaultService defaultService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public DefaultApiController(DefaultService defaultService, GeneratedRequestValidator generatedRequestValidator) {
        this.defaultService = defaultService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Void> catalogV1ProductsGet() {
        log.info("Processing catalogV1ProductsGet request");
        try {
            var response = defaultService.catalogV1ProductsGet();
            log.info("catalogV1ProductsGet completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process catalogV1ProductsGet: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> catalogV1ProductsPost() {
        log.info("Processing catalogV1ProductsPost request");
        try {
            var response = defaultService.catalogV1ProductsPost();
            log.info("catalogV1ProductsPost completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process catalogV1ProductsPost: {}", e.getMessage(), e);
            throw e;
        }
    }
}
