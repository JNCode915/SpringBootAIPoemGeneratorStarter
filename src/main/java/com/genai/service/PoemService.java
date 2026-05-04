package com.genai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PoemService {
	
	private final ChatClient chatClient;
	
	
	public PoemService(ChatClient.Builder chatClientBuilder) {
		super();
		this.chatClient = chatClientBuilder.build();
	}




	/**
	 * Generates a haiku based on the provided topic. 
	 * If the topic is null or blank, it defaults to "nature".
	 * The method constructs a prompt for the chat client to generate a haiku with specific instructions on format and content.
	 * The prompt instructs the model to create a concise haiku with vivid imagery, adhering to the 5-7-5 syllable structure,
	 * and to avoid adding any commentary or titles.
	 * The generated haiku is returned as a string. 
	 * If an error occurs during generation, an error message is returned instead.
	 * @param topic
	 * @return
	 */
	public String generateHaiku(String topic) {
		if (topic == null || topic.isBlank()) {
			topic = "nature"; // fallback topic
		}

		String prompt = "Write a concise haiku (5-7-5 syllables) about '" + topic
				+ "'. Use vivid imagery, keep it to 3 lines, and do not add any commentary or titles.";

		try {
			return chatClient.prompt().user(prompt).call().chatResponse().getResult().getOutput().getText();
		} catch (Exception e) {
			return "Error generating haiku: " + e.getMessage();
		}
	}

}
