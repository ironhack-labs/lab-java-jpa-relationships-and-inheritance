package org.ironhack.collections.lab.event.repository;

import org.ironhack.collections.lab.event.entity.Speaker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeakerRepository extends JpaRepository<Speaker, Long> {
}
