package br.com.gabxdev.infra.config;

import br.com.gabxdev.infra.properties.BrasilApiProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
@RequiredArgsConstructor
public class ApiBrasilConfig {

    @Bean(destroyMethod = "close")
    ExecutorService httpClientWriteVt() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }

    @Bean(destroyMethod = "close")
    ExecutorService httpClientCompletionPool() {
        return Executors.newFixedThreadPool(8);
    }

    @Bean
    public HttpClient jdkHttpClient(ExecutorService httpClientCompletionPool, BrasilApiProperties props) {
        return HttpClient.newBuilder()
                .connectTimeout(Duration.ofMillis(props.getConnectTimeoutMs()))
                .executor(httpClientCompletionPool)
                .followRedirects(HttpClient.Redirect.NEVER)
                .version(HttpClient.Version.HTTP_2)
                .build();
    }

    @Bean
    public ClientHttpRequestFactory requestFactory(HttpClient jdkHttpClient, ExecutorService httpClientWriteVt, BrasilApiProperties props) {
        JdkClientHttpRequestFactory jdkClientHttpRequestFactory = new JdkClientHttpRequestFactory(jdkHttpClient, httpClientWriteVt);

        jdkClientHttpRequestFactory.setReadTimeout(props.getResponseTimeoutMs());

        return jdkClientHttpRequestFactory;
    }

    @Bean
    public RestClient brasilApiRestClient(
            BrasilApiProperties props,
            ClientHttpRequestFactory requestFactory
    ) {
        return RestClient.builder()
                .requestFactory(requestFactory)
                .baseUrl(props.getBaseUrl())
                .build();
    }
}
