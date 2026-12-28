package com.spring.ai.chatbot.Entity;

public class ResEntity {
String title;
String Content;
String year;
public ResEntity(String title, String content, String year) {
	
	this.title = title;
	Content = content;
	this.year = year;
}
public ResEntity() {
	
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getContent() {
	return Content;
}
public void setContent(String content) {
	Content = content;
}
public String getYear() {
	return year;
}
public void setYear(String year) {
	this.year = year;
}



}
