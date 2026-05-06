package com.stackly.node_registration_api.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NodeResponseDto {

    private Long id;
    private String nodeName;
    private String ipAddress;
    private String status;
    private LocalDateTime createdAt;
}