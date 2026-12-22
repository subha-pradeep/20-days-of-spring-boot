package com.subha;

import org.springframework.stereotype.Component;

/**
 * A plain data object holding one user's name and id.
 * <p>
 * This class can't be a Spring bean ({@code @Component}). Spring would call the
 * only constructor and try to inject its parameters as beans. There are no
 * beans of type {@code String} or {@code Integer}, so startup would fail with
 * an UnsatisfiedDependencyException.
 * <p>
 * Beans are for services that one shared instance can serve. A user is data,
 * with a different name and id for each object, so create it with {@code new}.
 * <p>
 * If you still want Spring to manage a User, create it yourself and hand it
 * over: write a {@code @Bean} method in a {@code @Configuration} class that
 * returns {@code new User("Subha", 1)}. Spring calls the method once and keeps
 * the result as a bean. Then {@code @Autowired} can inject that bean wherever
 * it's needed.
 * <p>
 * {@code @Autowired} never creates objects. It only injects a bean that already
 * exists in the container.
 */
//@Component
public class User {
    private final String name;
    private final Integer id;

    public User(String name, Integer id){
        this.name=name;
        this.id=id;
    }

    public String getName() {
        return name;
    }

    public Integer getId() {
        return id;
    }
}
