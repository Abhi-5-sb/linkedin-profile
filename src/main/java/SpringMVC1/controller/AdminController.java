package SpringMVC1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class AdminController {
	@RequestMapping("/insert")
	@ResponseBody
	public String insertAdmin() {
		return "admin data inserted";
	}
	
	@RequestMapping("/delete")
	@ResponseBody
		public String deleteAdmin() {
		return "admin data deleted";
		
		}

}
