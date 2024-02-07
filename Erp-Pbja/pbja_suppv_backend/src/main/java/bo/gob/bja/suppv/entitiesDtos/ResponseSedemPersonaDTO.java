package bo.gob.bja.suppv.entitiesDtos;

import java.io.Serializable;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.Data;

@Data
public class ResponseSedemPersonaDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer data;
    private Boolean succeeded;
    private String message;
    private String errors;
    
}
