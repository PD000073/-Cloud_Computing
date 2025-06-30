package de.tum.in.ase.eist;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.net.MalformedURLException;
import java.net.URL;

class OnlineCourseTest {

	// TODO 3: Test setOnlineCourseUrl()
    @Test
    void testSetOnlineCourseUrlWithValidUrl() {
        OnlineCourse onlineCourse = new OnlineCourse("Advanced Java Programming");
        String validUrl = "http://example.com/course";

        try {
            onlineCourse.setUrl(validUrl);
            assertEquals(new URL(validUrl), onlineCourse.getUrl());
        } catch (MalformedURLException e) {
            fail("Expected no exception for valid URL, but got: " + e.getMessage());
        }
    }
    @Test
    void testSetOnlineCourseUrlWithInvalidUrl(){
        OnlineCourse onlineCourse = new OnlineCourse("Advanced Java Programming");
        String invalidUrl = "htp://invalid-url";

        assertThrows(MalformedURLException.class, () -> {
            onlineCourse.setUrl(invalidUrl);
        });
    }
}
