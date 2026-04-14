package com.example.javaspringproject;

import com.example.javaspringproject.dto.JournalistDto;
import com.example.javaspringproject.service.JournalistService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import java.util.Random;

@SpringBootTest
public class JournalistServiceTest {

    @Autowired
    private JournalistService journalistService;

    @Test
    void getAllTest() {
        List<JournalistDto> journalistDtos = journalistService.getAll();
        Assertions.assertNotNull(journalistDtos);
        Assertions.assertNotEquals(0, journalistDtos.size());

        for (JournalistDto journalistDto : journalistDtos) {
            Assertions.assertNotNull(journalistDto);
            Assertions.assertNotNull(journalistDto.getId());
            Assertions.assertNotNull(journalistDto.getFirstName());
            Assertions.assertNotNull(journalistDto.getLastName());
        }
    }

    @Test
    void getByIdTest() {
        List<JournalistDto> allJournalists = journalistService.getAll();
        if (allJournalists.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allJournalists.size());
        Long someId = allJournalists.get(randomIndex).getId();

        JournalistDto journalistDto = journalistService.getById(someId);
        Assertions.assertNotNull(journalistDto);
        Assertions.assertEquals(someId, journalistDto.getId());
        Assertions.assertNotNull(journalistDto.getFirstName());
        Assertions.assertNotNull(journalistDto.getLastName());

        JournalistDto nonExistent = journalistService.getById(-1L);
        Assertions.assertNull(nonExistent);
    }

    @Test
    void addJournalistTest() {
        JournalistDto journalistDto = new JournalistDto();
        journalistDto.setFirstName("Example");
        journalistDto.setLastName("example@email.com");

        JournalistDto createdJournalist = journalistService.addJournalist(journalistDto);

        Assertions.assertNotNull(createdJournalist);
        Assertions.assertNotNull(createdJournalist.getId());
        Assertions.assertEquals(journalistDto.getFirstName(), createdJournalist.getFirstName());
        Assertions.assertEquals(journalistDto.getLastName(), createdJournalist.getLastName());

        JournalistDto getJournalist = journalistService.getById(createdJournalist.getId());
        Assertions.assertNotNull(getJournalist);
        Assertions.assertEquals(createdJournalist.getId(), getJournalist.getId());
        Assertions.assertEquals(createdJournalist.getFirstName(), getJournalist.getFirstName());
        Assertions.assertEquals(createdJournalist.getLastName(), getJournalist.getLastName());
    }

    @Test
    void updateJournalistTest() {
        List<JournalistDto> allJournalists = journalistService.getAll();
        if (allJournalists.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allJournalists.size());
        Long someId = allJournalists.get(randomIndex).getId();

        JournalistDto journalistDto = new JournalistDto();
        journalistDto.setFirstName("Test");
        journalistDto.setLastName("Test@email.com");

        JournalistDto updatedJournalist = journalistService.updateJournalist(someId, journalistDto);
        Assertions.assertNotNull(updatedJournalist);
        Assertions.assertEquals(someId, updatedJournalist.getId());
        Assertions.assertEquals(journalistDto.getFirstName(), updatedJournalist.getFirstName());
        Assertions.assertEquals(journalistDto.getLastName(), updatedJournalist.getLastName());

        JournalistDto checkJournalist = journalistService.getById(someId);
        Assertions.assertNotNull(checkJournalist);
        Assertions.assertEquals(updatedJournalist.getId(), checkJournalist.getId());
        Assertions.assertEquals(updatedJournalist.getFirstName(), checkJournalist.getFirstName());
        Assertions.assertEquals(updatedJournalist.getLastName(), checkJournalist.getLastName());
    }

    @Test
    void deleteJournalistTest() {
        List<JournalistDto> allJournalists = journalistService.getAll();
        if (allJournalists.isEmpty()) return;
        Random random = new Random();
        int randomIndex = random.nextInt(allJournalists.size());
        Long someId = allJournalists.get(randomIndex).getId();
        Boolean result = journalistService.deleteJournalist(someId);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result);
        JournalistDto journalistDto = journalistService.getById(someId);
        Assertions.assertNull(journalistDto);
    }
}

