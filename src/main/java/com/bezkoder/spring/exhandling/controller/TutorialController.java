package com.bezkoder.spring.exhandling.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bezkoder.spring.exhandling.exception.ResourceNotFoundException;
import com.bezkoder.spring.exhandling.model.Tutorial;
import com.bezkoder.spring.exhandling.service.TutorialService;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api/v1/")
public class TutorialController {

	private final static Logger log = LoggerFactory.getLogger(TutorialController.class);

	TutorialService tutorialService;

	TutorialController(TutorialService tutorialService) {
		this.tutorialService = tutorialService;
	}

	@GetMapping("/tutorials")
	public ResponseEntity<List<Tutorial>> getAllTutorials(@RequestParam(required = false) String title) {
		log.info("getAllTutorials");
		List<Tutorial> tutorials = tutorialService.gettotorialsList(title);

		if (tutorials.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		log.info("getAllTutorials finished");
		return new ResponseEntity<>(tutorials, HttpStatus.OK);
	}

	@GetMapping("/tutorials/{id}")
	public ResponseEntity<Tutorial> getTutorialById(@PathVariable("id") long id) {
		log.info("getTutorialById");
		Tutorial tutorial = tutorialService.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Not found Tutorial with id = " + id));
		log.info("getTutorialById ended");
		return new ResponseEntity<>(tutorial, HttpStatus.OK);
	}

	@PostMapping("/tutorials")
	public ResponseEntity<Tutorial> createTutorial(@Validated @RequestBody Tutorial tutorial) {
		log.info("createTutorial");
		Tutorial _tutorial = tutorialService
				.createTutorial(new Tutorial(null, tutorial.getTitle(), tutorial.getDescription(), false));
		
		
		log.info("createTutorial ended");
		return new ResponseEntity<>(_tutorial, HttpStatus.CREATED);
	}

	@PutMapping("/tutorials/{id}")
	public ResponseEntity<Tutorial> updateTutorial(@PathVariable("id") long id, @RequestBody Tutorial tutorial) {
		log.info("updateTutorial");
		Tutorial _tutorial = tutorialService.updateTutorial(tutorial);
		log.info("updateTutorial Ended");
		return new ResponseEntity<>(_tutorial, HttpStatus.OK);
	}

	@DeleteMapping("/tutorials/{id}")
	public ResponseEntity<HttpStatus> deleteTutorial(@PathVariable("id") Long id) {

		log.info("deleteTutorial");
		tutorialService.deleteTutorial(id);
		log.info("deleteTutorial ended");

		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@DeleteMapping("/tutorials")
	public ResponseEntity<HttpStatus> deleteAllTutorials() {
		log.info("deleteAllTutorials");
		tutorialService.deleteAllTutorials();
		log.info("deleteAllTutorials ended");
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@GetMapping("/tutorials/published")
	public ResponseEntity<List<Tutorial>> findByPublished() {
		log.info("findByPublished");
		List<Tutorial> tutorials = tutorialService.findPublishedTutorials();

		if (tutorials.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		log.info("findByPublished ended");
		return new ResponseEntity<>(tutorials, HttpStatus.OK);
	}

}
