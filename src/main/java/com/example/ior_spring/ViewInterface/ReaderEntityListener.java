package com.example.ior_spring.ViewInterface;

import com.example.ior_spring.entity.Reader;
import jakarta.persistence.*;

public class ReaderEntityListener {

    @PrePersist
    public void prePersist(Reader reader) {
        System.out.println("🟢 Reader ma zostać zapisany: " + reader.getFirstName() + " " + reader.getLastName());
    }

    @PostPersist
    public void postPersist(Reader reader) {
        System.out.println("✅ Reader zapisany: " + reader.getFirstName() + " " + reader.getLastName());
    }

    @PreRemove
    public void preRemove(Reader reader) {
        System.out.println("🗑 Reader ma zostać usunięty: " + reader.getFirstName() + " " + reader.getLastName());
    }

    @PostRemove
    public void postRemove(Reader reader) {
        System.out.println("❌ Reader usunięty: " + reader.getFirstName() + " " + reader.getLastName());
    }

    @PreUpdate
    public void preUpdate(Reader reader) {
        System.out.println("🔄 Reader przed aktualizacją: " + reader.getFirstName() + " " + reader.getLastName());
    }

    @PostUpdate
    public void postUpdate(Reader reader) {
        System.out.println("✅ Reader po aktualizacji: " + reader.getFirstName() + " " + reader.getLastName());
    }
}
