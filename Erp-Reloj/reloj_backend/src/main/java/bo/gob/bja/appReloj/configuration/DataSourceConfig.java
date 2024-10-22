package bo.gob.bja.appReloj.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateProperties;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateSettings;
import org.springframework.boot.autoconfigure.orm.jpa.JpaProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;
import java.util.Map;

@Configuration
public class DataSourceConfig {
	
	 @Autowired
	    private JpaProperties jpaProperties;
	    @Autowired
	    private HibernateProperties hibernateProperties;

	    @Bean(name = "primaryDataSource")
	    @Primary
	    @ConfigurationProperties(prefix =  "spring.datasource.primary")
	    public DataSource firstDataSource(){
	        return DataSourceBuilder.create().build();
	    }

	    @Bean(name = "secondaryDataSource")
	    @ConfigurationProperties(prefix = "spring.datasource.secondary")
	    public DataSource secondDataSource(){
	        return DataSourceBuilder.create().build();
	    }

		@Bean(name = "thirdDataSource")
	    @ConfigurationProperties(prefix = "spring.datasource.third")
	    public DataSource thirdDataSource(){
	        return DataSourceBuilder.create().build();
	    }

		@Bean(name = "fourthDataSource")
	    @ConfigurationProperties(prefix = "spring.datasource.fourth")
	    public DataSource fourthDataSource(){
	        return DataSourceBuilder.create().build();
	    }

		@Bean(name = "fifthDataSource")
	    @ConfigurationProperties(prefix = "spring.datasource.fifth")
	    public DataSource fifthDataSource(){
	        return DataSourceBuilder.create().build();
	    }

		@Bean(name = "sixthDataSource")
	    @ConfigurationProperties(prefix = "spring.datasource.sixth")
	    public DataSource sixthDataSource(){
	        return DataSourceBuilder.create().build();
	    }

	    @Bean(name = "vendorProperties")
	    public Map<String, Object> getVendorProperties() {
	        return hibernateProperties.determineHibernateProperties(
	                jpaProperties.getProperties(), new HibernateSettings());
	    }
}
