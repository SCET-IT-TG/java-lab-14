package com.scet;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final List<Student> students = new ArrayList<>();
    // TODO: Implement @GetMapping and @PostMapping
}
