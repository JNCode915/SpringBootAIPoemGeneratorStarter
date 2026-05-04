package com.genai.model;

/**
 * Model class holder for haiku generation request. 
 * It contains the topic for which the haiku is to be generated and the generated haiku itself.
 */
public class HaikuRequest {
	
	private String topic;
	private String haiku;
	
	public String getTopic() {
		return topic;
	}

	public String getHaiku() {
		return haiku;
	}

	public void setHaiku(String haiku) {
		this.haiku = haiku;
	}

	public void setTopic(String topic) {
		this.topic = topic;
	}

	public HaikuRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	public HaikuRequest(String topic, String haiku) {
		super();
		this.topic = topic;
		this.haiku = haiku;
	}
	
	

}
