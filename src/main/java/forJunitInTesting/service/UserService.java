package forJunitInTesting.service;


import forJunitInTesting.model.User;

import java.util.Map;

public interface UserService {
    User createUser(String firstName,
                    String lastName,
                    String email,
                    String password,
                    String repeatPassword);
    Map<String, String> getUserDetails(String id);
}
