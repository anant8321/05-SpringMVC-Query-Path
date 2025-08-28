package in.AnantIT.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller					// to handle request and response
@RequestMapping("/u2")		// to solve ambiguity problem
public class NewController {
	
	@GetMapping("/t1")		// map this controller method with http get request			
	// give the key = value on browser url : http://localhost:9090/u1/u2/t1?name=Anant
	public ModelAndView getMsg(@RequestParam("name") String myName) {
		ModelAndView mav = new ModelAndView();
		String str = "Hello " + myName;
		mav.addObject("id",str);
		
//		String tr1 = null;
//		int l = tr1.length();
		
		mav.setViewName("user");
		return mav;
	}
	
	@GetMapping("/t2/{name}")			// give the value on browser url : http://localhost:9090/u1/u2/t2/Anant
	public ModelAndView getMsg2(@PathVariable("name") String myName) {		// also known as positional parameters
		ModelAndView mav = new ModelAndView();
		String str = "Good Morning " + myName;
		mav.addObject("id",str);
		mav.setViewName("user");
		return mav;
	}
	
	@GetMapping("/t3")
//	@ResponseBody 		// 'user' become the direct response to client instead of user.html
	public String getMsg3(Model m) {			// Model(data stored in key:value) is an interface while MAV is a class
		m.addAttribute("id", "This is another way, instead of ModelAndView..");
		return "user";
	}
	
	@GetMapping("/t4")
	@ResponseBody 			// send direct response to client. without this, dispatcher will find html file of name - This is a direct return message
	public String getMsg4() {
		return "This is a direct return message";
	}
}


// @RestController (don't have any UI page) = @Controller + @ResponseBody
// @PostMapping = when we have to handle the post request, i.e., when we have to submit the form from UI to DB