package generics;

// Generic Interface
interface Repository<T, ID> {
    void save(T entity);
    T findById(ID id);
}

class UserRepository implements Repository<String, Integer> {
    @Override
    public void save(String user) {
        System.out.println("Saving User: " + user);
    }

    @Override
    public String findById(Integer id) {
        return "User with ID: " + id;
    }
}

public class GenericInterfaceDemo {
    public static void main(String[] args) {
        Repository<String, Integer> repo = new UserRepository();
        repo.save("Aditi");
        System.out.println(repo.findById(101));
    }
}
