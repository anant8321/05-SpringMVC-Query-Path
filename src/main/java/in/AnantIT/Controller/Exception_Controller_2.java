package in.AnantIT.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/u3")
public class Exception_Controller_2 {

	@GetMapping("/except")
	public String anyName(Model m) {
		m.addAttribute("id", "This is the most important information message here.");
		int i = 10/0;
		return "user";
	}
	
//	@ExceptionHandler(value = Exception.class)		// Local Exception Handler (only for u3 controller)
//	public String handleException() {
//		return "exceptionPage";
//	}													// Both of these methods work exactly same.
	
	@ExceptionHandler(value = Exception.class)		// Local Exception Handler (only for u3 controller)
	public String handleException(Exception e) {
		System.out.println(e.getMessage());				// Prints on console only.
		return "exceptionPage";
	}
}
