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
        entityManagerFactoryRef = "entityManagerFactoryThird",
        transactionManagerRef = "transactionManagerThird",
        basePackages = {"bo.gob.bja.appReloj.daoThird"}
)
public class ThirdConfig {
	
    @Autowired
	    @Qualifier("thirdDataSource")
	    private DataSource thirdDataSource;

	    @Autowired
	    @Qualifier("vendorProperties")
	    private Map<String, Object> vendorProperties;	    

	    @Bean(name = "entityManagerFactoryThird")
	    public LocalContainerEntityManagerFactoryBean entityManagerFactorySecondary(EntityManagerFactoryBuilder builder){
	    	return builder
	                .dataSource(thirdDataSource)
	                .properties(vendorProperties)
	                .packages("bo.gob.bja.appReloj.entitiesThird")
	                .persistenceUnit("thirdPersistenceUnit")
	                .build();
	    }

	    @Bean(name = "entityManagerThird")
	    public EntityManager entityManager(EntityManagerFactoryBuilder builder) throws SQLException{
	        return entityManagerFactorySecondary(builder).getObject().createEntityManager();
	    }

	    @Bean(name = "transactionManagerThird")
	    PlatformTransactionManager transactionManagerSecondary(EntityManagerFactoryBuilder builder) throws SQLException{
	        return new JpaTransactionManager(entityManagerFactorySecondary(builder).getObject());
	    }
}
