package bo.gob.bja.pbjaGerencial.configuration;

import java.sql.SQLException;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.sql.DataSource;

import org.hibernate.cfg.AvailableSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        entityManagerFactoryRef = "entityManagerFactorySecondary",
        transactionManagerRef = "transactionManagerSecondary",
        basePackages = {"bo.gob.bja.pbjaGerencial.daoSecondary"}
)
public class SecondaryConfig {
	 @Autowired
	    @Qualifier("secondaryDataSource")
	    private DataSource secondaryDataSource;

	    @Autowired
	    @Qualifier("vendorProperties")
	    private Map<String, Object> vendorProperties;	    

	    @Bean(name = "entityManagerFactorySecondary")
	    public LocalContainerEntityManagerFactoryBean entityManagerFactorySecondary(EntityManagerFactoryBuilder builder) throws SQLException{
	    	vendorProperties.put(AvailableSettings.HBM2DDL_AUTO, "none");
	    	vendorProperties.put(AvailableSettings.DIALECT, "org.hibernate.dialect.SQLServer2012Dialect");
	    	return builder
	                .dataSource(secondaryDataSource)
	                .properties(vendorProperties)
	                .packages("bo.gob.bja.pbjaGerencial.entitiesSecondary")
	                .persistenceUnit("secondaryPersistenceUnit")
	                .build();
	    }

	    @Bean(name = "entityManagerSecondary")
	    public EntityManager entityManager(EntityManagerFactoryBuilder builder) throws SQLException{
	        return entityManagerFactorySecondary(builder).getObject().createEntityManager();
	    }

	    @Bean(name = "transactionManagerSecondary")
	    PlatformTransactionManager transactionManagerSecondary(EntityManagerFactoryBuilder builder) throws SQLException{
	        return new JpaTransactionManager(entityManagerFactorySecondary(builder).getObject());
	    }
}
