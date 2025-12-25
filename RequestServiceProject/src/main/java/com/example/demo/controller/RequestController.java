package com.example.demo.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.service.RequestService;

@Controller
@RequestMapping("/api")
public class RequestController {
	RequestService ref;
	
	public RequestController(RequestService ref) {
		this.ref = ref;
	}
	
	@GetMapping("/show1/{name}")
	@ResponseBody
	String method1(@PathVariable String name) {
		String content = ref.generateMessage(name);
		return content;
	}
	
	@GetMapping("/show2")
	@ResponseBody
	String method2(@RequestParam String name) {
		String content = ref.generateMessage(name);
		return content;
	}
	
	@PostMapping("/show3")
	@ResponseBody
	String method3(@RequestBody Map<String, String> req) {
		String name = req.get("username");
		String content = ref.generateMessage(name);
		return content;
	}
}
