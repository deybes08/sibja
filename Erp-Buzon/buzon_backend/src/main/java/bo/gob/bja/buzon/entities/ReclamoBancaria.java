package bo.gob.bja.buzon.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name ="reclamo_bancaria", schema = "buzon")
@PrimaryKeyJoinColumn(name = "id_reclamo")
public class ReclamoBancaria extends Reclamo{
    
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSucursalEntidadBancaria")
    private SucursalEntidadBancaria sucursalentidadbancaria;
    
}
