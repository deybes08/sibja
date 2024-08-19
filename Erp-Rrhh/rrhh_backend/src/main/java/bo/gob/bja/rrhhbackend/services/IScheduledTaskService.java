package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.ScheduledTask;

public interface IScheduledTaskService {
    
    public List<ScheduledTask> findAll();

    public ScheduledTask findById(Long id);

    public ScheduledTask save(ScheduledTask scheduledTask);

    public void delete(Long id);
}
