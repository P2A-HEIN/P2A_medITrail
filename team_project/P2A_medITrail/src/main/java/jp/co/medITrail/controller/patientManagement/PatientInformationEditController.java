package jp.co.medITrail.controller.patientManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.servlet.http.HttpSession;
import jp.co.medITrail.entity.Employee;
import jp.co.medITrail.entity.Patient;
import jp.co.medITrail.form.PatientInformationEditForm;
import jp.co.medITrail.repository.EmployeeRepository;
import jp.co.medITrail.repository.PatientRepository;

@Controller
public class PatientInformationEditController {

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	@RequestMapping(path = "/employee/patientEdit", method = RequestMethod.GET)
	public String patientInformationEdit(Integer patId,
			HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (patId == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository
				.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		Patient patient = patientRepository
				.findByPatIdAndHosIdAndDeleteFlag(patId, hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		PatientInformationEditForm form = new PatientInformationEditForm();

		form.setPatId(patient.getPatId());
		form.setPatName(patient.getPatName());
		form.setBirth(patient.getBirth());
		form.setGender(patient.getGender());

		model.addAttribute("patientInformationEditForm", form);

		return "employee/patientEdit";
	}

	@RequestMapping(path = "/employee/patientEditCheck", method = RequestMethod.POST)
	public String patientInformationEditCheck(
			PatientInformationEditForm form,
			HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (form.getPatId() == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository
				.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		Patient patient = patientRepository
				.findByPatIdAndHosIdAndDeleteFlag(form.getPatId(), hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		model.addAttribute("patientInformationEditForm", form);

		return "employee/patientEditCheck";
	}

	@RequestMapping(path = "/employee/patientEdit/back", method = RequestMethod.POST)
	public String patientInformationEditBack(
			PatientInformationEditForm form,
			HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (form.getPatId() == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository
				.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		Patient patient = patientRepository
				.findByPatIdAndHosIdAndDeleteFlag(form.getPatId(), hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		model.addAttribute("patientInformationEditForm", form);

		return "employee/patientEdit";
	}

	@RequestMapping(path = "/employee/patientEditCompletion", method = RequestMethod.POST)
	public String patientInformationEditComplete(
			PatientInformationEditForm form,
			HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (form.getPatId() == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository
				.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		Patient patient = patientRepository
				.findByPatIdAndHosIdAndDeleteFlag(form.getPatId(), hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		patient.setPatName(form.getPatName());
		patient.setBirth(form.getBirth());
		patient.setGender(form.getGender());

		patientRepository.save(patient);

		model.addAttribute("patId", patient.getPatId());

		return "employee/patientEditCompletion";
	}

}