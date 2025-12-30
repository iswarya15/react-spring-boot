
By default, a method in a class annotated with `@Controller` returns a **view name (HTML)**.
If we want the method to return data (like JSON), we add the` @ResponseBody` annotation to the method.
Instead of adding `@ResponseBody` to every method, we can use `@RestController`, which is a combination of `@Controller` and `@ResponseBody`. 
This makes _JSON (or other data) the default response_ for all methods in the controller.

### Common Annotations Used: 

* `@Controller` → meant for MVC / JSP / Thymeleaf views 

* `@ResponseBody` → tells Spring to write the return value directly to the HTTP response

* `@RestController` → best for REST APIs, returns JSON by default

* `@CrossOrigin` &rarr; is used to enable CORS so that a frontend running on a different origin (like React on port 3000) can access the Spring Boot backend.

```
@RestController
@CrossOrigin(origins = "http://localhost:3000")
```

**@PathVariable vs @RequestBody** : 

* Use `@PathVariable` when data is _part of the URL path_ itself — **usually to identify a specific resource**.

* Use `@RequestBody` when data is _sent in the HTTP request body_, usually as JSON, **to create or update a resource**.

* `@PathVariable` is used to read values from the URL path, while `@RequestBody` is used to read JSON data sent in the HTTP request body.

```
public List<JobPost> 
findByTitleContainingOrDescriptionContaining(String title, String description);
```

👉 It fetches all JobPost records where:

* title contains the given text
OR

* description contains the given text

🔹 How Spring Data JPA understands this

Spring parses the method name:

* findBy &rarr; Start of query
* Title &rarr; Entity field
* Containing &rarr;	LIKE %value%
* Or &rarr;	Logical OR
* Description &rarr;	Entity field
* Containing &rarr;	LIKE %value%