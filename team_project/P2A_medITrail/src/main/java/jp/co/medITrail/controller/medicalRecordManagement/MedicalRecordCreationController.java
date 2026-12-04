
package jp.co.medITrail.controller.medicalRecordManagement;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.servlet.http.HttpSession;
import jp.co.medITrail.entity.Employee;
import jp.co.medITrail.entity.FixedText;
import jp.co.medITrail.entity.MedicalRecord;
import jp.co.medITrail.entity.Patient;
import jp.co.medITrail.entity.Questionnaire;
import jp.co.medITrail.form.MedicalRecordCreationForm;
import jp.co.medITrail.repository.EmployeeRepository;
import jp.co.medITrail.repository.FixedTextRepository;
import jp.co.medITrail.repository.MedicalRecordRepository;
import jp.co.medITrail.repository.PatientRepository;
import jp.co.medITrail.repository.QuestionnaireRepository;

@Controller
public class MedicalRecordCreationController {

	@Autowired
	private MedicalRecordRepository medicalRecordRepository;

	@Autowired
	private QuestionnaireRepository questionnaireRepository;

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private FixedTextRepository fixedTextRepository;

	@RequestMapping(path = "/employee/medicalRecordRegist", method = RequestMethod.GET)
	public String medicalRecordCreation(Integer patId, Integer questionnaireId, MedicalRecordCreationForm form,
			Model model) {

		form.setPatId(patId);
		form.setQuestionnaireId(questionnaireId);

		model.addAttribute("medicalRecordCreationForm", form);

		List<FixedText> fixedTextList = fixedTextRepository.findByDeleteFlagOrderByCategoryAscTitleAsc(0);

		model.addAttribute("fixedTextList", fixedTextList);
		LinkedHashSet<String> categorySet = new LinkedHashSet<>();

		for (FixedText fixedText : fixedTextList) {
			categorySet.add(fixedText.getCategory());
		}

		List<String> categoryList = new ArrayList<>(categorySet);

		model.addAttribute("categoryList", categoryList);

		return "employee/medicalRecordRegist";
	}

	@RequestMapping(path = "/employee/medicalRecordRegistCheck", method = RequestMethod.POST)
	public String medicalRecordCreationCheck(MedicalRecordCreationForm form, HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null || form.getPatId() == null || form.getQuestionnaireId() == null) {

			model.addAttribute("errorMessage", "ログイン情報、患者情報、または問診票情報を取得できませんでした。");

			return "employee/medicalRecordRegist";
		}

		Employee employee = employeeRepository.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			model.addAttribute("errorMessage", "ログイン中の職員情報が見つからないか、利用できない状態です。");

			return "employee/medicalRecordRegist";
		}

		Patient patient = patientRepository.findByPatIdAndHosIdAndDeleteFlag(form.getPatId(), hosId, 0);

		if (patient == null) {
			model.addAttribute("errorMessage", "指定された患者が見つからないか、登録された病院が異なります。");

			return "employee/medicalRecordRegist";
		}

		Questionnaire questionnaire = questionnaireRepository.findByQuestionnaireIdAndPatId(form.getQuestionnaireId(),
				form.getPatId());

		if (questionnaire == null) {
			model.addAttribute("errorMessage", "指定された患者の問診票が見つかりませんでした。");

			return "employee/medicalRecordRegist";
		}

		model.addAttribute("medicalRecordCreationForm", form);
		model.addAttribute("patient", patient);
		model.addAttribute("employee", employee);

		return "employee/medicalRecordRegistCheck";
	}

	@RequestMapping(path = "/employee/medicalRecordRegist/back", method = RequestMethod.POST)
	public String medicalRecordCreationBack(MedicalRecordCreationForm form, HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null || form.getPatId() == null || form.getQuestionnaireId() == null) {

			model.addAttribute("errorMessage", "ログイン情報、患者情報、または問診票情報を取得できませんでした。");

			return "employee/medicalRecordRegist";
		}

		Employee employee = employeeRepository.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			model.addAttribute("errorMessage", "ログイン中の職員情報が見つからないか、利用できない状態です。");

			return "employee/medicalRecordRegist";
		}

		Patient patient = patientRepository.findByPatIdAndHosIdAndDeleteFlag(form.getPatId(), hosId, 0);

		if (patient == null) {
			model.addAttribute("errorMessage", "指定された患者が見つからないか、登録された病院が異なります。");
			return "employee/medicalRecordRegist";
		}

		Questionnaire questionnaire = questionnaireRepository.findByQuestionnaireIdAndPatId(form.getQuestionnaireId(),
				form.getPatId());

		if (questionnaire == null) {
			model.addAttribute("errorMessage", "指定された患者の問診票が見つかりませんでした。");

			return "employee/medicalRecordRegist";
		}

		model.addAttribute("medicalRecordCreationForm", form);

		List<FixedText> fixedTextList = fixedTextRepository.findByDeleteFlagOrderByCategoryAscTitleAsc(0);

		model.addAttribute("fixedTextList", fixedTextList);

		LinkedHashSet<String> categorySet = new LinkedHashSet<>();

		for (FixedText fixedText : fixedTextList) {
			categorySet.add(fixedText.getCategory());
		}

		List<String> categoryList = new ArrayList<>(categorySet);

		model.addAttribute("categoryList", categoryList);
		
		return "employee/medicalRecordRegist";
	}

	@RequestMapping(path = "/employee/medicalRecordRegistCompletion", method = RequestMethod.POST)
	public String medicalRecordCreationComplete(MedicalRecordCreationForm form, HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null || form.getPatId() == null || form.getQuestionnaireId() == null) {

			model.addAttribute("errorMessage", "ログイン情報、患者情報、または問診票情報を取得できませんでした。");

			return "employee/medicalRecordRegist";
		}

		Employee employee = employeeRepository.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			model.addAttribute("errorMessage", "ログイン中の職員情報が見つからないか、利用できない状態です。");

			return "employee/medicalRecordRegist";
		}

		Patient patient = patientRepository.findByPatIdAndHosIdAndDeleteFlag(form.getPatId(), hosId, 0);

		if (patient == null) {
			model.addAttribute("errorMessage", "指定された患者が見つからないか、登録された病院が異なります。");
			return "employee/medicalRecordRegist";
		}

		Questionnaire questionnaire = questionnaireRepository.findByQuestionnaireIdAndPatId(form.getQuestionnaireId(),
				form.getPatId());

		if (questionnaire == null) {
			model.addAttribute("errorMessage", "指定された患者の問診票が見つかりませんでした。");

			return "employee/medicalRecordRegist";
		}

		Integer medId = medicalRecordRepository.getNextMedicalRecord();

		MedicalRecord medicalRecord = new MedicalRecord();

		medicalRecord.setMedId(medId);
		medicalRecord.setPatId(form.getPatId());
		medicalRecord.setQuestionnaireId(form.getQuestionnaireId());
		medicalRecord.setCreatedEmpId(empId);
		medicalRecord.setUpdatedEmpId(empId);

		medicalRecord.setDiagnosisDetails(form.getDiagnosisDetails());
		medicalRecord.setTreatmentDetails(form.getTreatmentDetails());
		medicalRecord.setPrescriptionDetails(form.getPrescriptionDetails());
		medicalRecord.setRemarks(form.getRemarks());

		Date now = new Date();
		medicalRecord.setCreatedDate(now);
		medicalRecord.setUpdatedDate(now);

		medicalRecordRepository.save(medicalRecord);

		model.addAttribute("patId", form.getPatId());

		return "employee/medicalRecordRegistCompletion";
	}

}
