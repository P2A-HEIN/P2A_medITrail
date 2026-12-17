package jp.co.medITrail.validation;

import java.util.HashSet;
import java.util.Set;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SymptomsValidator
		implements ConstraintValidator<ValidSymptoms, String> {

	private static final Set<String> VALID_SYMPTOMS = Set.of(
			"耳の痛み",
			"耳だれ",
			"耳鳴り",
			"聞こえにくさ",
			"鼻づまり",
			"鼻水",
			"くしゃみ",
			"花粉症",
			"のどの痛み",
			"声のかすれ",
			"痰が絡む",
			"めまい",
			"発熱",
			"せき");

	@Override
	public boolean isValid(String value,
			ConstraintValidatorContext context) {

		if (value == null || value.isEmpty()) {
			return true;
		}

		String[] symptoms = value.split(",", -1);

		if (symptoms.length > VALID_SYMPTOMS.size()) {
			return false;
		}

		Set<String> selectedSymptoms = new HashSet<>();

		for (String symptom : symptoms) {

			if (!VALID_SYMPTOMS.contains(symptom)) {
				return false;
			}

			if (!selectedSymptoms.add(symptom)) {
				return false;
			}
		}

		return true;
	}
}