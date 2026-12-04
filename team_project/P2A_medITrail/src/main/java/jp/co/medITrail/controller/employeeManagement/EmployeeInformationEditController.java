package jp.co.medITrail.controller.employeeManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.servlet.http.HttpSession;
import jp.co.medITrail.entity.Employee;
import jp.co.medITrail.repository.EmployeeRepository;

@Controller
public class EmployeeInformationEditController {
	@Autowired
	private EmployeeRepository employeeRepository;

	@RequestMapping(path = "/admin/empEdit", method = RequestMethod.GET)
	public String employeeInformationEdit(Integer empId, HttpSession session, Model model) {

		Integer hosId = (Integer) session.getAttribute("hosId");

		Employee employee = employeeRepository.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/admin/empList";
		}

		model.addAttribute("employee", employee);

		return "admin/empEdit";
	}

	@RequestMapping(path = "/admin/empEditCheck", method = RequestMethod.POST)
	public String employeeInformationEditCheck(Integer empId, String empName, String jobType, Model model,
			HttpSession session) {

		Integer hosId = (Integer) session.getAttribute("hosId");

		Employee employee = employeeRepository.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/admin/empList";
		}

		if (empName == null || empName.isBlank()) {
			return "redirect:/admin/empEdit?empId=" + empId;
		}

		if (empName.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 100) {
			return "redirect:/admin/empEdit?empId=" + empId;
		}

		if (jobType == null || jobType.isBlank()) {
			return "redirect:/admin/empEdit?empId=" + empId;
		}

		if (!jobType.equals("医師")
				&& !jobType.equals("看護師")
				&& !jobType.equals("受付/医療事務")) {
			return "redirect:/admin/empEdit?empId=" + empId;
		}

		model.addAttribute("empId", empId);
		model.addAttribute("empName", empName);
		model.addAttribute("jobType", jobType);

		return "admin/empEditCheck";
	}

	@RequestMapping(path = "/admin/empEdit/back", method = RequestMethod.POST)
	public String employeeInformationEditBack(
			Integer empId, String empName, String jobType,
			HttpSession session, Model model) {

		Integer hosId = (Integer) session.getAttribute("hosId");

		Employee employee = employeeRepository
				.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/admin/empList";
		}

		Employee inputEmployee = new Employee();

		inputEmployee.setEmpId(empId);
		inputEmployee.setEmpName(empName);
		inputEmployee.setJobType(jobType);

		model.addAttribute("employee", inputEmployee);

		return "admin/empEdit";
	}

	@RequestMapping(path = "/admin/empEditCompletion", method = RequestMethod.POST)
	public String employeeInformationEditCompletion(
			Integer empId, String empName, String jobType, HttpSession session, Model model) {

		Integer hosId = (Integer) session.getAttribute("hosId");

		Employee employee = employeeRepository.findByEmpIdAndHosIdAndDeleteFlag(empId, hosId, 0);

		if (employee == null) {
			return "redirect:/admin/empList";
		}

		if (empName == null || empName.isBlank()) {
			return "redirect:/admin/empEdit?empId=" + empId;
		}

		if (empName.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 100) {
			return "redirect:/admin/empEdit?empId=" + empId;
		}

		if (jobType == null || jobType.isBlank()) {
			return "redirect:/admin/empEdit?empId=" + empId;
		}

		if (!jobType.equals("医師")
				&& !jobType.equals("看護師")
				&& !jobType.equals("受付/医療事務")) {
			return "redirect:/admin/empEdit?empId=" + empId;
		}

		employee.setEmpName(empName);
		employee.setJobType(jobType);

		employeeRepository.save(employee);

		model.addAttribute("empName", empName);

		return "admin/empEditCompletion";
	}

}