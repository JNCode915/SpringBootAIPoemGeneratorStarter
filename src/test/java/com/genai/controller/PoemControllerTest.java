package com.genai.controller;

import com.genai.model.HaikuRequest;
import com.genai.service.PoemService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PoemControllerTest {

    @Mock
    private PoemService poemService;

    @Mock
    private Model model;

    @InjectMocks
    private PoemController poemController;

    @Test
    void getInfo_shouldReturnHaikuGeneratorAndAddHaikuRequestToModel() {
        String view = poemController.getInfo(model);
        assertEquals("haiku_generator", view);
        // model should receive an attribute named "haikuRequest" with a HaikuRequest instance
        verify(model).addAttribute(eq("haikuRequest"), any(HaikuRequest.class));
    }

    @Test
    void generateHaiku_shouldCallServiceAndPopulateModel() {
        HaikuRequest req = new HaikuRequest();
        req.setTopic("mountain");

        when(poemService.generateHaiku("mountain")).thenReturn("peak\nwind\nstone");

        String view = poemController.generateHaiku(req, model);

        assertEquals("haiku_generator", view);
        // the haiku should be set on the request
        assertEquals("peak\nwind\nstone", req.getHaiku());

        verify(poemService).generateHaiku("mountain");
        verify(model).addAttribute("haikuRequest", req);
    }
}
