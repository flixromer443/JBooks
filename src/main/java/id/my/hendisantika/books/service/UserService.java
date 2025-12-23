package id.my.hendisantika.books.service;

import id.my.hendisantika.books.entity.Books;
import id.my.hendisantika.books.repository.BooksRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<Books> getAllUsers() {
      log.info("Getting all users");
        return userRepository.findAll();
    }

    public Books getUserById(Long id) {
        log.info("Getting user by id {}", id);
        return userRepository.findById(id).orElse(null);
    }
}
