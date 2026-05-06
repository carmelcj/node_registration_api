package com.stackly.node_registration_api.service;

import com.stackly.node_registration_api.dto.NodeRequestDto;
import com.stackly.node_registration_api.dto.NodeResponseDto;
import java.util.List;

public interface NodeService {
    NodeResponseDto registerNode(NodeRequestDto requestDto);
    List<NodeResponseDto> getAllNodes();
    NodeResponseDto getNodeById(Long id);
}