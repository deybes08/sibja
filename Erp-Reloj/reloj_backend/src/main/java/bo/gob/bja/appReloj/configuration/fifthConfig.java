package bo.gob.bja.appReloj.configuration;

import java.sql.SQLException;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.sql.DataSource;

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
        entityManagerFactoryRef = "entityManagerFactoryFifth",
        transactionManagerRef = "transactionManagerFifth",
        basePackages = {"bo.gob.bja.appReloj.daoFifth"}
)
public class fifthConfig {
    @Autowired
	    @Qualifier("fifthDataSource")
	    private DataSource fifthDataSource;

	    @Autowired
	    @Qualifier("vendorProperties")
	    private Map<String, Object> vendorProperties;	    

	    @Bean(name = "entityManagerFactoryFifth")
	    public LocalContainerEntityManagerFactoryBean entityManagerFactorySecondary(EntityManagerFactoryBuilder builder){
	    	return builder
	                .dataSource(fifthDataSource)
	                .properties(vendorProperties)
	                .packages("bo.gob.bja.appReloj.entitiesFifth")
	                .persistenceUnit("fifthPersistenceUnit")
	                .build();
	    }

	    @Bean(name = "entityManagerFifth")
	    public EntityManager entityManager(EntityManagerFactoryBuilder builder) throws SQLException{
	        return entityManagerFactorySecondary(builder).getObject().createEntityManager();
	    }

	    @Bean(name = "transactionManagerFifth")
	    PlatformTransactionManager transactionManagerSecondary(EntityManagerFactoryBuilder builder) throws SQLException{
	        return new JpaTransactionManager(entityManagerFactorySecondary(builder).getObject());
	    }
}
