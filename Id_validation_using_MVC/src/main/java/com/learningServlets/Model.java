package com.learningServlets;

public class Model {
	
	String name;
	int id;
	
	public Model(String name,int id) {
		this.name = name;
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public int getId() {
		return id;
	}
}