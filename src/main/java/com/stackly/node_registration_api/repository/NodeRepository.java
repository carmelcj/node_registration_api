package com.stackly.node_registration_api.repository;

import com.stackly.node_registration_api.entity.Node;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NodeRepository extends JpaRepository<Node, Long> {
    Optional<Node> findByIpAddress(String ipAddress);
    boolean existsByIpAddress(String ipAddress);
}