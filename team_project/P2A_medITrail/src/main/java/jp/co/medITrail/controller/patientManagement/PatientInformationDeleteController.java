package jp.co.medITrail.controller.patientManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.servlet.http.HttpSession;
import jp.co.medITrail.entity.Employee;
import jp.co.medITrail.entity.Patient;
import jp.co.medITrail.repository.EmployeeRepository;
import jp.co.medITrail.repository.PatientRepository;

@Controller
public class PatientInformationDeleteController {

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	@RequestMapping(path = "/employee/patientDeleteCheck", method = RequestMethod.POST)
	public String patientInformationDeleteCheck(Integer patId, HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (patId == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		Patient patient = patientRepository.findByPatIdAndHosIdAndDeleteFlag(patId, hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		model.addAttribute("patient", patient);

		return "employee/patientDeleteCheck";
	}

	@RequestMapping(path = "/employee/patientDeleteCompletion", method = RequestMethod.POST)
	public String patientInformationDeleteComplete(Integer patId, HttpSession session, Model model) {

		Integer empId = (Integer) session.getAttribute("empId");
		Integer hosId = (Integer) session.getAttribute("hosId");

		if (empId == null || hosId == null) {
			return "redirect:/";
		}

		if (patId == null) {
			return "redirect:/employee/patientList";
		}

		Employee employee = employeeRepository.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/";
		}

		Patient patient = patientRepository.findByPatIdAndHosIdAndDeleteFlag(patId, hosId, 0);

		if (patient == null) {
			return "redirect:/employee/patientList";
		}

		patient.setDeleteFlag(1);

		patientRepository.save(patient);

		model.addAttribute("patient", patient);

		return "employee/patientDeleteCompletion";
	}
}