# SOLID Principles - User Management CRUD Application


## S - Single Responsibility Principle (SRP)

### Definition

A class should have only one reason to change.

### Implementation

#### User.java  - Responsible only for storing user data.


#### UserService.java  -  Responsible only for user-related business logic.


#### EmailService.java -  Responsible only for sending email notifications.

---

## O - Open/Closed Principle (OCP)

### Definition

Software entities should be open for extension but closed for modification.

### Implementation

The application can support new repository types without changing existing code.

Current implementation:

```java
public class InMemoryUserRepository
        implements UserRepository {
}
```

New implementation:

```java
public class MongoUserRepository
        implements UserRepository {
}
```

UserService remains unchanged:

```java
public class UserService {
    private UserRepository repository;
}
```

### Benefit

New features can be added without modifying tested and working code.

---

## L - Liskov Substitution Principle (LSP)

### Definition

Objects of a subclass should be replaceable with objects of their parent type.

### Implementation

Both repository implementations can be substituted anywhere a UserRepository is expected.

```java
UserRepository repository =
        new InMemoryUserRepository();
```

or

```java
UserRepository repository =
        new MongoUserRepository();
```

Both work correctly with:

```java
UserService service =
        new UserService(repository);
```

### Benefit

The application can switch implementations without affecting functionality.

---

## I - Interface Segregation Principle (ISP)

### Definition

Clients should not be forced to depend on methods they do not use.

### Bad Design

```java
public interface UserRepository {

    void create(User user);
    void read(int id);
    void update(User user);
    void delete(int id);

    void sendEmail(User user);
}
```

Repository classes would be forced to implement email functionality.

### Good Design

Repository responsibilities:

```java
public interface UserRepository {

    void create(User user);
    User read(int id);
    void update(User user);
    void delete(int id);
}
```

Email responsibilities:

```java
public interface EmailService {

    void sendEmail(User user);
}
```

### Benefit

Interfaces remain small, focused, and easy to maintain.

---

## D - Dependency Inversion Principle (DIP)

### Definition

High-level modules should depend on abstractions, not concrete implementations.

### Bad Design

```java
public class UserService {

    private InMemoryUserRepository repository =
            new InMemoryUserRepository();
}
```

### Good Design

```java
public class UserService {

    private UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }
}
```

Dependency injection:

```java
UserRepository repository =
        new InMemoryUserRepository();

UserService service =
        new UserService(repository);
```

### Benefit

The service layer is independent of the repository implementation.
