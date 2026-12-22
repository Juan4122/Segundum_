package pasarela.retrofit;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

@Configuration
public class RetrofitConfig {
	
	@Bean
    public PasarelaRestClient pasarelaRestClient() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://usuarios:8080/")
                .addConverterFactory(JacksonConverterFactory.create())
                .build();
        return retrofit.create(PasarelaRestClient.class);
    }
    
}
