package jp.co.medITrail.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LoginForm {

	@NotBlank(message = "{login.hosId.required}")
	@Pattern(regexp = "^(?=.*[1-9])[0-9]{1,8}$|^$", message = "{login.hosId.invalid}")
	private String hosId;

	@NotBlank(message = "{login.userId.required}")
	@Pattern(regexp = "^(?=.*[1-9])[0-9]{1,8}$|^$", message = "{login.userId.invalid}")
	private String userId;

	@NotBlank(message = "{password.required}")
	@Size(min = 4, max = 100, message = "{password.size}")
	@Pattern(regexp = "[0-9]*", message = "{password.pattern}")
	private String password;

	public String getHosId() {
		return hosId;
	}

	public void setHosId(String hosId) {
		this.hosId = hosId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}