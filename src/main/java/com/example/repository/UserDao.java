package com.example.repository;

import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import com.example.entity.User;

@Repository
public class UserDao {
	
@Autowired
private RedisTemplate<String,Object>redisTemplate;
	
	private static final String KEY = "USER";
	
	
	//saving user with TTL
	@CachePut(value = "users", key = "#user.userId")
	
	public User save (User user) {
	redisTemplate.opsForHash().put(KEY,user.getUserId(),user);
	redisTemplate.expire(KEY, 5, TimeUnit.MINUTES);
	return user;
	
	

}
	//fetch user
	@Cacheable(value = "users", key = "#userId")
	public User get(String userId) {
		return (User) redisTemplate.opsForHash().get(KEY, userId);
		
		
	}
	//find all
	public Map <Object,Object>findAll(){
		return redisTemplate.opsForHash().entries (KEY);
		
	
		
	}
	// delete user
	@CacheEvict(value = "users", key = "#userId")
	public void delete (String userId) {
		redisTemplate.opsForHash().delete (KEY,userId);
		
		
	}	
	
	// update user
	
	public User updateUser (String userId,User user) {
		user.setUserId(userId);
		redisTemplate.opsForHash().put(KEY, userId,user);
		return user;
		
	}
	
}
