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
import jp.co.medITrail.form.MedicalRecordEditForm;
import jp.co.medITrail.repository.EmployeeRepository;
import jp.co.medITrail.repository.FixedTextRepository;
import jp.co.medITrail.repository.MedicalRecordRepository;
import jp.co.medITrail.repository.PatientRepository;

@Controller
public class MedicalRecordEditController {

	@Autowired
	private MedicalRecordRepository medicalRecordRepository;

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private FixedTextRepository fixedTextRepository;

	@RequestMapping(path = "/employee/medicalRecordEdit", method = RequestMethod.GET)
	public String medicalRecordEdit(Integer medId, HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (medId == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository
				.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		MedicalRecord medicalRecord = medicalRecordRepository
				.findById(medId).orElse(null);

		if (medicalRecord == null) {
			return "redirect:/employee/patientList";
		}

		Patient patient = patientRepository
				.findByPatIdAndHosIdAndDeleteFlag(
						medicalRecord.getPatId(), hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		MedicalRecordEditForm form = new MedicalRecordEditForm();

		form.setMedId(medicalRecord.getMedId());
		form.setDiagnosisDetails(medicalRecord.getDiagnosisDetails());
		form.setTreatmentDetails(medicalRecord.getTreatmentDetails());
		form.setPrescriptionDetails(medicalRecord.getPrescriptionDetails());
		form.setRemarks(medicalRecord.getRemarks());

		List<FixedText> fixedTextList = fixedTextRepository
				.findByDeleteFlagOrderByCategoryAscTitleAsc(0);

		LinkedHashSet<String> categorySet = new LinkedHashSet<>();

		for (FixedText fixedText : fixedTextList) {
			categorySet.add(fixedText.getCategory());
		}

		List<String> categoryList = new ArrayList<>(categorySet);

		model.addAttribute("medicalRecordEditForm", form);
		model.addAttribute("patient", patient);
		model.addAttribute("employee", employee);
		model.addAttribute("fixedTextList", fixedTextList);
		model.addAttribute("categoryList", categoryList);

		return "employee/medicalRecordEdit";
	}

	@RequestMapping(path = "/employee/medicalRecordEditCheck", method = RequestMethod.POST)
	public String medicalRecordEditCheck(MedicalRecordEditForm form,
			HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (form.getMedId() == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository
				.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		MedicalRecord medicalRecord = medicalRecordRepository
				.findById(form.getMedId()).orElse(null);

		if (medicalRecord == null) {
			return "redirect:/employee/patientList";
		}

		Patient patient = patientRepository
				.findByPatIdAndHosIdAndDeleteFlag(
						medicalRecord.getPatId(), hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		model.addAttribute("medicalRecordEditForm", form);
		model.addAttribute("patient", patient);
		model.addAttribute("employee", employee);

		return "employee/medicalRecordEditCheck";
	}

	@RequestMapping(path = "/employee/medicalRecordEdit/back", method = RequestMethod.POST)
	public String medicalRecordEditBack(MedicalRecordEditForm form,
			HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (form.getMedId() == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository
				.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		MedicalRecord medicalRecord = medicalRecordRepository
				.findById(form.getMedId()).orElse(null);

		if (medicalRecord == null) {
			return "redirect:/employee/patientList";
		}

		Patient patient = patientRepository
				.findByPatIdAndHosIdAndDeleteFlag(
						medicalRecord.getPatId(), hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		List<FixedText> fixedTextList = fixedTextRepository
				.findByDeleteFlagOrderByCategoryAscTitleAsc(0);

		LinkedHashSet<String> categorySet = new LinkedHashSet<>();

		for (FixedText fixedText : fixedTextList) {
			categorySet.add(fixedText.getCategory());
		}

		List<String> categoryList = new ArrayList<>(categorySet);

		model.addAttribute("medicalRecordEditForm", form);
		model.addAttribute("patient", patient);
		model.addAttribute("employee", employee);
		model.addAttribute("fixedTextList", fixedTextList);
		model.addAttribute("categoryList", categoryList);

		return "employee/medicalRecordEdit";
	}

	@RequestMapping(path = "/employee/medicalRecordEditCompletion", method = RequestMethod.POST)
	public String medicalRecordEditComplete(MedicalRecordEditForm form,
			HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (form.getMedId() == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository
				.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		MedicalRecord medicalRecord = medicalRecordRepository
				.findById(form.getMedId()).orElse(null);

		if (medicalRecord == null) {
			return "redirect:/employee/patientList";
		}

		Patient patient = patientRepository
				.findByPatIdAndHosIdAndDeleteFlag(
						medicalRecord.getPatId(), hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		medicalRecord.setDiagnosisDetails(form.getDiagnosisDetails());
		medicalRecord.setTreatmentDetails(form.getTreatmentDetails());
		medicalRecord.setPrescriptionDetails(form.getPrescriptionDetails());
		medicalRecord.setRemarks(form.getRemarks());

		medicalRecord.setUpdatedEmpId(empId);
		medicalRecord.setUpdatedDate(new Date());

		medicalRecordRepository.save(medicalRecord);

		model.addAttribute("patId", patient.getPatId());

		return "employee/medicalRecordEditCompletion";
	}

}