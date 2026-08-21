package com.example.my_feature_app;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.todo.TodoApplication;

class MyFeatureAppApplicationTests {

	@Test
	void applicationIsAnnotatedAsSpringBootApplication() {
		assertTrue(TodoApplication.class.isAnnotationPresent(SpringBootApplication.class));
	}

}
