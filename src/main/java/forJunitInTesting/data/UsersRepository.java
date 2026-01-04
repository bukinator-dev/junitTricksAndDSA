package forJunitInTesting.data;


import forJunitInTesting.model.User;

public interface UsersRepository {
    boolean save(User user);
    User findById(String id);
}
