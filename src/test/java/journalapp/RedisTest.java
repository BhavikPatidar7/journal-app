package journalapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTest {
    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    public void testRedis(){
        redisTemplate.opsForValue().set("test", "bhavik@gmail.com");
        Object email = redisTemplate.opsForValue().get("salary");
        redisTemplate.delete("salary");
        int a = 1;
    }
}
