package com.example.webhook.enums;

public enum Role {
    ACCOUNT_OWNER,   // full access to their own account's endpoints, keys, events
    INGESTION_ONLY,  // API key scoped to just POST /events — can't manage endpoints/keys
    READ_ONLY        // can view delivery history/audit logs, can't create or modify anything
}
