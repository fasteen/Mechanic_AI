package com.minaiproject.versionone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173/")
public class MechanicController {

    @Autowired
    private MechanicService mechanicService;

   @PostMapping("/analyze")
    public IssueResponse analyze(@RequestBody Model request) {
        return mechanicService.analyze(request.getDescription());
    }
    
    
}
