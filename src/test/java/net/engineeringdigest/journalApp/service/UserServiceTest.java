package net.engineeringdigest.journalApp.service;


import net.engineeringdigest.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Disabled
@SpringBootTest
public class UserServiceTest {

    @Autowired
    UserRepository userRepository;



    @ParameterizedTest
    @ValueSource(strings= {
            "ali","hasan","hasanadmin","aliadmin","aliadmin1","aliadmin2"
    })
    public void TestFindByUserName(String name){
        assertNotNull(userRepository.findByUsername(name));
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,2,3",
            "2,2,4",
            "5,5,11"
    })
    public void add(int a,int b, int exp){
        assertEquals(exp,a+b);
    }


}
