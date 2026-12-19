package io.github.suruchi8.jobtrackr.application;

import io.github.suruchi8.jobtrackr.user.User;
import io.github.suruchi8.jobtrackr.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.utility.TestcontainersConfiguration;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional
public class JobApplicationRepositoryTest {
    @Autowired
    UserRepository users;

    @Autowired
    JobApplicationRepository applications;

    @Test
    void findUserByEmailIgnoreCase() {

        users.save(new User(
                "suruchi@example.com",
                "hash",
                "Suruchi"));
        var found = users.findByEmailIgnoreCase("SURUCHI@Example.com");

        assertThat(found).isPresent();
        assertThat(found.get().getFullName()).isEqualTo("Suruchi");
    }

    @Test
    void cannotFindAnotherUserApplication(){
        User alice = users.save(new User("alice@example.com","hash","Alice"));
        User bob = users.save(new User("bob@example.com","hash","Bob"));

        var app = new JobApplication(alice);
        app.setCompany("google");
        app.setPosition("software engineer");
        app.setStatus(ApplicationStatus.APPLIED);
        applications.save(app);

        var aliceResult = applications.findByIdAndUserId(app.getId(), alice.getId());
        var bobResult = applications.findByIdAndUserId(app.getId(), bob.getId());

        assertThat(aliceResult).isPresent();
        assertThat(bobResult).isEmpty();

    }
}
