package com.oladapo.Contact.Directory.dto;

import java.time.Instant;

public record ContactDto(Long id,
                         String name,
                         String email,
                         String phone,
                         Instant createdAt,
                         Instant updatedAt) { }
