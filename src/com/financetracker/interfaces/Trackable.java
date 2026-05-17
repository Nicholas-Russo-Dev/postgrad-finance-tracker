package com.financetracker.interfaces;

import java.time.LocalDateTime;

public interface Trackable {
    long getEntryId();
    double getAmount();
    String getEntryType();
    LocalDateTime getDate();
    String getDescription();
    String getSummary();
}
