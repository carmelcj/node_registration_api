package com.stackly.node_registration_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NodeRequestDto {

    @NotBlank(message = "Node name is required")
    private String nodeName;

    @NotBlank(message = "IP address is required")
    @Pattern(
            regexp = "^((25[0-5]|2[0-4]\\d|[01]?\\d\\d?)\\.){3}(25[0-5]|2[0-4]\\d|[01]?\\d\\d?)$",
            message = "Invalid IP address format"
    )
    private String ipAddress;

    @NotBlank(message = "Status is required")
    private String status;
}