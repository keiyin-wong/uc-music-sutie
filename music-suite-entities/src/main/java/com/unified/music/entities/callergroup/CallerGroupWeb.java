package com.unified.music.entities.callergroup;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.greeting.Greeting;

public class CallerGroupWeb {
	
	private boolean greetingEnabled;
	private long greetingId;
	private Greeting greeting;
	private Collection collection;

	public boolean isGreetingEnabled() {
		return greetingEnabled;
	}
	public void setGreetingEnabled(boolean greetingEnabled) {
		this.greetingEnabled = greetingEnabled;
	}
	public long getGreetingId() {
		return greetingId;
	}
	public void setGreetingId(long greetingId) {
		this.greetingId = greetingId;
	}
	public Greeting getGreeting() {
		return greeting;
	}
	public void setGreeting(Greeting greeting) {
		this.greeting = greeting;
	}
	public Collection getCollection() {
		return collection;
	}
	public void setCollection(Collection collection) {
		this.collection = collection;
	}
}
