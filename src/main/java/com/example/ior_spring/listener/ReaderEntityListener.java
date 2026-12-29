package com.example.ior_spring.listener;

import com.example.ior_spring.entity.Reader;
import jakarta.persistence.*;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ReaderEntityListener {

    @PrePersist
    public void prePersist(Reader reader) {
        log.info("Saving new reader");
    }

    @PostPersist
    public void postPersist(Reader reader) {
        log.info("Reader saved {}", reader.getId());
    }

    @PreRemove
    public void preRemove(Reader reader) {
        log.info("Removing reader {}", reader.getId());
    }

    @PostRemove
    public void postRemove(Reader reader) {
        log.info("Reader removed {}", reader.getId());
    }

    @PreUpdate
    public void preUpdate(Reader reader) {
        log.info("Updating reader {}", reader.getId());
    }

    @PostUpdate
    public void postUpdate(Reader reader) {
        log.info("Reader updated {}", reader.getId());
    }
}
