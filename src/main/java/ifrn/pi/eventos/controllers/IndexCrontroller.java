package ifrn.pi.eventos.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class IndexCrontroller {
	@RequestMapping("/")
	public String index() {
		System.out.println("Chamou o metodo index");
		return "home";
	}

}
