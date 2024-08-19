package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.ScheduledTask;

public interface IScheduledTaskDao extends JpaRepository<ScheduledTask, Long> {
    
}
