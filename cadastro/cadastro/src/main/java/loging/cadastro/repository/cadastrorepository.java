    package loging.cadastro.repository;

    import loging.cadastro.model.cadastromodel;
    import org.springframework.stereotype.Repository;

    import java.util.*;
    import java.util.concurrent.atomic.AtomicLong;

    @Repository
    public class cadastrorepository {

        private final Map<Long, cadastromodel> database = new HashMap<>();
        private final AtomicLong idCounter = new AtomicLong(1);

        public cadastromodel save(cadastromodel user) {
            user.setId(idCounter.getAndIncrement());
            database.put(user.getId(), user);
            return user;
        }

        public Optional<cadastromodel> findById(Long id) {
            return Optional.ofNullable(database.get(id));
        }

        public List<cadastromodel> findAll() {
            return new ArrayList<>(database.values());
        }

        public boolean existsByUsername(String username){
            return database.values().stream()
                    .anyMatch(u -> u.getUsername().equalsIgnoreCase(username));
        }
    }