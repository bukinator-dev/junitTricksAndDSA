package forJunitInTesting.service;


import forJunitInTesting.data.UsersRepository;
import forJunitInTesting.model.User;

import java.util.Map;
import java.util.UUID;

public class UserServiceImpl implements UserService {

    UsersRepository usersRepository;
    EmailVerificationService emailVerificationService;

    public UserServiceImpl(UsersRepository usersRepository,
                           EmailVerificationService emailVerificationService) {
        this.usersRepository = usersRepository;
        this.emailVerificationService = emailVerificationService;
    }

    @Override
    public User createUser(String firstName,
                           String lastName,
                           String email,
                           String password,
                           String repeatPassword) {

        if(firstName == null || firstName.trim().length() == 0) {
            throw new IllegalArgumentException("User's first name is empty");
        }

        if(lastName == null || lastName.trim().length() == 0) {
            throw new IllegalArgumentException("User's last name is empty");
        }
        User user = new User(firstName, lastName, email, UUID.randomUUID().toString());

        boolean isUserCreated;

        try {
            isUserCreated = usersRepository.save(user);
        } catch (RuntimeException ex) {
            throw new UserServiceException(ex.getMessage());
        }

        if(!isUserCreated) throw new UserServiceException("Could not create user");

        try {
            emailVerificationService.scheduleEmailConfirmation(user);
        } catch(RuntimeException ex) {
            throw new UserServiceException(ex.getMessage());
        }

        return user;

    }

    public void demoMethod() {
        System.out.println("Demo method");
    }

    public Boolean saveUser(String bob, String builder) {
        return usersRepository.save(new User(bob,builder,"demoEmail", "demoId"));
    }

    public Map<String, String> updateUser(String id, Map<String,String> updatedDetails){

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("User id is empty");
        }
        if (updatedDetails == null || updatedDetails.isEmpty()) {
            return Map.of();
        }

        User existing;
        try {
            existing = usersRepository.findById(id);
        } catch (RuntimeException ex) {
            throw new UserServiceException(ex.getMessage());
        }

        if (existing == null) {
            throw new UserServiceException("User not found");
        }

        String newFirst = updatedDetails.getOrDefault("firstName", existing.getFirstName());
        String newLast = updatedDetails.getOrDefault("lastName", existing.getLastName());
        String newEmail = updatedDetails.getOrDefault("email", existing.getEmail());

        if (newFirst == null || newFirst.trim().isEmpty()) {
            throw new IllegalArgumentException("User's first name is empty");
        }
        if (newLast == null || newLast.trim().isEmpty()) {
            throw new IllegalArgumentException("User's last name is empty");
        }

        boolean emailChanged = !newEmail.equals(existing.getEmail());

        User updatedUser = new User(newFirst, newLast, newEmail, existing.getId());

        boolean saved;
        try {
            saved = usersRepository.save(updatedUser);
        } catch (RuntimeException ex) {
            throw new UserServiceException(ex.getMessage());
        }

        if (!saved) {
            throw new UserServiceException("Could not update user");
        }

        if (emailChanged) {
            try {
                emailVerificationService.scheduleEmailConfirmation(updatedUser);
            } catch (RuntimeException ex) {
                throw new UserServiceException(ex.getMessage());
            }
        }

        return Map.of(
                "id", updatedUser.getId(),
                "firstName", updatedUser.getFirstName(),
                "lastName", updatedUser.getLastName(),
                "email", updatedUser.getEmail()
        );
    }

    @Override
    public Map<String, String> getUserDetails(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("User id is empty");
        }

        User user = usersRepository.findById(id);
        if (user == null) {
            throw new UserServiceException("User not found");
        }

        return Map.of(
                "id", user.getId(),
                "firstName", user.getFirstName(),
                "lastName", user.getLastName(),
                "email", user.getEmail()
        );
    }
}
