package com.stackly.node_registration_api.service.impl;

import com.stackly.node_registration_api.dto.NodeRequestDto;
import com.stackly.node_registration_api.dto.NodeResponseDto;
import com.stackly.node_registration_api.entity.Node;
import com.stackly.node_registration_api.exception.ResourceNotFoundException;
import com.stackly.node_registration_api.repository.NodeRepository;
import com.stackly.node_registration_api.service.NodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NodeServiceImpl implements NodeService {

    private final NodeRepository nodeRepository;

    @Override
    public NodeResponseDto registerNode(NodeRequestDto requestDto) {
        Node node = Node.builder()
                .nodeName(requestDto.getNodeName())
                .ipAddress(requestDto.getIpAddress())
                .status(requestDto.getStatus())
                .build();

        Node savedNode = nodeRepository.save(node);
        return mapToResponseDto(savedNode);
    }

    @Override
    public List<NodeResponseDto> getAllNodes() {
        return nodeRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public NodeResponseDto getNodeById(Long id) {
        Node node = nodeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Node not found with id: " + id));
        return mapToResponseDto(node);
    }

    private NodeResponseDto mapToResponseDto(Node node) {
        return NodeResponseDto.builder()
                .id(node.getId())
                .nodeName(node.getNodeName())
                .ipAddress(node.getIpAddress())
                .status(node.getStatus())
                .createdAt(node.getCreatedAt())
                .build();
    }
}