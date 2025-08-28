package in.AnantIT.GlobalException;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice				// Used to achieve global exception
public class AppGlobalException {
	@ExceptionHandler(value = Exception.class)		// Local Exception Handler (only for u3 controller)
	public String handleException(Exception e) {
		System.out.println(e.getMessage());				// Prints on console only.
		return "exceptionPage";
	}
}
