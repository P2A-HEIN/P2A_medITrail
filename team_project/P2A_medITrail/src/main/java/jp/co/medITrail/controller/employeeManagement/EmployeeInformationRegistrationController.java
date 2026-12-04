
package jp.co.medITrail.controller.employeeManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.servlet.http.HttpSession;
import jp.co.medITrail.entity.Employee;
import jp.co.medITrail.form.EmployeeInformationRegistrationForm;
import jp.co.medITrail.repository.EmployeeRepository;

@Controller
public class EmployeeInformationRegistrationController {

	@Autowired
	private EmployeeRepository employeeRepository;

	@RequestMapping(path = "/admin/empRegist", method = RequestMethod.GET)
	public String employeeInformationRegistration(HttpSession session) {

		session.removeAttribute("registrationPassword");

		return "admin/empRegist";
	}

	@RequestMapping(path = "/admin/empRegistCheck", method = RequestMethod.POST)
	public String employeeInformationRegistrationCheck(
			EmployeeInformationRegistrationForm form, HttpSession session) {

		session.setAttribute("registrationPassword", form.getPassword());
		form.setPassword(null);

		return "admin/empRegistCheck";
	}

	@RequestMapping(path = "/admin/empRegist/back", method = RequestMethod.POST)
	public String employeeInformationRegistrationBack(
			EmployeeInformationRegistrationForm form,
			HttpSession session, Model model) {

		session.removeAttribute("registrationPassword");

		form.setPassword(null);

		model.addAttribute("employeeInformationRegistrationForm", form);

		return "admin/empRegist";
	}

	@RequestMapping(path = "/admin/empRegistCompletion", method = RequestMethod.POST)
	public String employeeInformationRegistrationCompletion(
			EmployeeInformationRegistrationForm form, HttpSession session) {

		String password = (String) session.getAttribute("registrationPassword");

		if (password == null) {
			return "redirect:/admin/empRegist";
		}

		Integer hosId = (Integer) session.getAttribute("hosId");
		Integer empId = employeeRepository.getNextEmployee();

		Employee employee = new Employee();

		employee.setEmpId(empId);
		employee.setHosId(hosId);
		employee.setEmpName(form.getEmpName());
		employee.setJobType(form.getJobType());
		employee.setPassword(password);
		employee.setDeleteFlag(0);

		employeeRepository.save(employee);

		session.removeAttribute("registrationPassword");

		return "admin/empRegistCompletion";
	}

}