package com.example.weather_tracker.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

/*import redis.clients.jedis.DefaultJedisClientConfig;
import redis.clients.jedis.HostAndPort;
import redis.clients.jedis.JedisClientConfig;
import redis.clients.jedis.UnifiedJedis;*/

@Configuration
public class WebConfig {

    @Bean
    public WebClient.Builder webBuilder() {
        return WebClient.builder();
    }

    /*
     * @Bean
     * public UnifiedJedis connectRedis() {
     * JedisClientConfig config = DefaultJedisClientConfig.builder()
     * .user("default")
     * .password("MUKNVGv1ib3B1wg0G8PJ8dUB6uT35oFB")
     * .build();
     * 
     * UnifiedJedis jedis = new UnifiedJedis(
     * new HostAndPort("redis-10291.crce283.ap-south-1-2.ec2.cloud.redislabs.com",
     * 10291),
     * config);
     * return jedis;
     * }
     */

}
