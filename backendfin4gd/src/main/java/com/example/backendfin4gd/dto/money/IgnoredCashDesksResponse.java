package com.example.backendfin4gd.dto.money;

import java.util.List;
import java.util.UUID;

public record IgnoredCashDesksResponse(
        UUID organizationId,
        List<String> cashDeskIds
) {
}