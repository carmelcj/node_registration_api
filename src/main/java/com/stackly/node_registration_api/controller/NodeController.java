package com.stackly.node_registration_api.controller;

import com.stackly.node_registration_api.dto.NodeRequestDto;
import com.stackly.node_registration_api.dto.NodeResponseDto;
import com.stackly.node_registration_api.service.NodeService;
import com.stackly.node_registration_api.util.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nodes")
@RequiredArgsConstructor
@Tag(name = "Node Controller", description = "APIs for registering and managing monitoring nodes")
public class NodeController {

    private final NodeService nodeService;

    @PostMapping("/register")
    @Operation(summary = "Register a new node", description = "Saves a new monitoring node to the database")
    public ResponseEntity<ApiResponse<NodeResponseDto>> registerNode(
            @Valid @RequestBody NodeRequestDto requestDto) {

        NodeResponseDto response = nodeService.registerNode(requestDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Node registered successfully", response));
    }

    @GetMapping
    @Operation(summary = "Get all nodes", description = "Returns a list of all registered nodes")
    public ResponseEntity<ApiResponse<List<NodeResponseDto>>> getAllNodes() {
        List<NodeResponseDto> nodes = nodeService.getAllNodes();
        return ResponseEntity.ok(ApiResponse.success("Nodes fetched successfully", nodes));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get node by ID", description = "Returns a single node by its ID")
    public ResponseEntity<ApiResponse<NodeResponseDto>> getNodeById(@PathVariable Long id) {
        NodeResponseDto node = nodeService.getNodeById(id);
        return ResponseEntity.ok(ApiResponse.success("Node fetched successfully", node));
    }
}