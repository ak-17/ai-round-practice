package bank;

import java.time.LocalDateTime;

public record Transaction(String fromId, String toId, int amount, long fee, LocalDateTime at) {}
