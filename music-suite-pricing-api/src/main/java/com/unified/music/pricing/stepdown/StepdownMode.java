package com.unified.music.pricing.stepdown;

public enum StepdownMode {
	IMMEDIATE {
		String value() {
			return IMMEDIATE.toString().toLowerCase();
		}
	},
	NEXT_DAY {
		String value() {
			return NEXT_DAY.toString().toLowerCase();
		}
	};
	
	abstract String value();
}
