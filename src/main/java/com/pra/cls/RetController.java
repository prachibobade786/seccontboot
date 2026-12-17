package com.pra.cls;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RetController {
	private RetvalsRepository rr;
	public RetController(RetvalsRepository r) {
		this.rr=r;
		
	}
	
	@GetMapping("/retrval")
	public String retMyVal() {
		String jj="";
		RetVals ra=rr.findById(1).get();
		jj=ra.getValsent()+"Sent by"+ra.getSname();
		return jj;
	}
	
	@GetMapping("/retpval")
	public Books retValObj() {
		RetVals ra=rr.findById(1).get();
		Books b=null;
		String jj=ra.getValsent();
		String[] arr=jj.split(";");
		b=new Books(Integer.valueOf(arr[0]),arr[1],arr[2],arr[3]);
		return b;
	}

}
