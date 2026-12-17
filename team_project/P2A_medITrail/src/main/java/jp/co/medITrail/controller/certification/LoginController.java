package jp.co.medITrail.controller.certification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jp.co.medITrail.entity.Admin;
import jp.co.medITrail.entity.Employee;
import jp.co.medITrail.form.LoginForm;
import jp.co.medITrail.repository.AdminRepository;
import jp.co.medITrail.repository.EmployeeRepository;

@Controller
public class LoginController {

	@Autowired
	private AdminRepository adminRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	@RequestMapping(path = "/", method = RequestMethod.GET)
	public String loginPage(
			@ModelAttribute("loginForm") LoginForm loginForm) {

		return "login";
	}

	@RequestMapping(path = "/login", method = RequestMethod.POST)
	public String login(
			@Valid @ModelAttribute("loginForm") LoginForm loginForm,
			BindingResult bindingResult,
			HttpSession session,
			HttpServletRequest request) {

		if (bindingResult.hasErrors()) {
			loginForm.setPassword(null);
			return "login";
		}

		Integer hosId = Integer.valueOf(loginForm.getHosId());
		Integer userId = Integer.valueOf(loginForm.getUserId());
		String password = loginForm.getPassword();

		Admin admin = adminRepository
				.findByHosIdAndAdminIdAndPassword(
						hosId, userId, password);

		if (admin != null) {
			request.changeSessionId();
			session.removeAttribute("empId");
			session.setAttribute("hosId", hosId);
			session.setAttribute("role", "admin");
			session.setAttribute("loginUserName", admin.getAdminName());
			session.setAttribute("loginJobType", "管理者");

			return "redirect:/admin/empList";
		}

		Employee employee = employeeRepository
				.findByHosIdAndEmpIdAndPasswordAndDeleteFlag(
						hosId, userId, password, 0);

		if (employee != null) {
			request.changeSessionId();
			session.setAttribute("hosId", hosId);
			session.setAttribute("empId", employee.getEmpId());
			session.setAttribute("role", "employee");
			session.setAttribute("loginUserName", employee.getEmpName());
			session.setAttribute("loginJobType", employee.getJobType());

			return "redirect:/employee/empTop";
		}

		bindingResult.reject("login.error");
		loginForm.setPassword(null);

		return "login";
	}

	@RequestMapping(path = "/employee/empTop", method = RequestMethod.GET)
	public String employeeTop() {
		return "employee/empTop";
	}
}