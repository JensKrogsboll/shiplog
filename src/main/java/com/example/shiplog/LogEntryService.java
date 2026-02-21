package com.example.shiplog;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogEntryService {

    private final LogEntryRepository repository;

    public LogEntryService(LogEntryRepository repository) {
        this.repository = repository;
    }

    public LogEntry save(LogEntry entry) {
        return repository.save(entry);
    }

    public List<LogEntry> findAll() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "timestamp"));
    }
}
