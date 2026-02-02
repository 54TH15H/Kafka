package com.kafka.spring.model;

public class Course {

	private String courseId;
	private String title;
	private String trainer;
	private String price;
	
	private static int id = 0;
	
	public Course() {
		id++;
		this.courseId = "courseId_"+id;
		this.title = "title_"+id;
		this.trainer = "trainer_"+id;
		this.price = "price_"+id;
	}
	
	public Course(String courseId, String title, String trainer, String price) {
		super();
		this.courseId = courseId;
		this.title = title;
		this.trainer = trainer;
		this.price = price;
	}

	public String getCourseId() {
		return courseId;
	}

	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTrainer() {
		return trainer;
	}

	public void setTrainer(String trainer) {
		this.trainer = trainer;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", title=" + title + ", trainer=" + trainer + ", price=" + price + "]";
	}
	
}
