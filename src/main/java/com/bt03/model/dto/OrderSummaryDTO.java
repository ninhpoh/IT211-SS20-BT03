package com.bt03.model.dto;

import java.util.List;

public record OrderSummaryDTO(double total_spent, List<String> purchased_items) {}