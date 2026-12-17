package jp.co.medITrail.validation;

import java.nio.charset.StandardCharsets;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ByteSizeValidator
		implements ConstraintValidator<ByteSize, String> {

	private int max;

	@Override
	public void initialize(ByteSize annotation) {
		this.max = annotation.max();
	}

	@Override
	public boolean isValid(String value,
			ConstraintValidatorContext context) {

		if (value == null) {
			return true;
		}

		int byteLength = value.getBytes(StandardCharsets.UTF_8).length;

		return byteLength <= max;
	}
}