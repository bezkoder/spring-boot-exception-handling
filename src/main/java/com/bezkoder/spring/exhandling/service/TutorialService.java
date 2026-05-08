package com.bezkoder.spring.exhandling.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bezkoder.spring.exhandling.model.Tutorial;
import com.bezkoder.spring.exhandling.repository.TutorialRepository;

@Service
@Transactional
public class TutorialService {

	private static final Logger log = LoggerFactory.getLogger(TutorialService.class);

	private final TutorialRepository tutorialRepository;

	public TutorialService(TutorialRepository tutorialRepository) {
		this.tutorialRepository = tutorialRepository;
	}

	public List<Tutorial> gettotorialsList(String title) {
		log.info("gettotorialsList");
		List<Tutorial> tutorials = new ArrayList<>();

		if (null == title)
			// tutorialRepository.findAll().forEach(tutorials::add);
			tutorialRepository.findAll().forEach((toturial) -> tutorials.add(toturial));

		else
			tutorialRepository.findByTitleContaining(title).forEach(tutorials::add);
		log.info("gettotorialsList finished");
		return tutorials;
	}

	public Optional<Tutorial> findById(long id) {
		log.info("findById");
		Optional<Tutorial> tutorial = tutorialRepository.findById(id);

		return tutorial;
	}

	public Tutorial createTutorial(Tutorial tutorial) {
		log.info("createTutorial");
		return tutorialRepository.save(tutorial);
	}

	public Tutorial updateTutorial(Tutorial tutorial) {
		log.info("updateTutorial");
		return tutorialRepository.save(tutorial);
	}

	public void deleteTutorial(long id) {
		log.info("deleteTutorial");
		tutorialRepository.deleteById(id);
	}

	public void deleteAllTutorials() {
		log.info("deleteAllTutorials");
		tutorialRepository.deleteAll();
	}

	public List<Tutorial> findPublishedTutorials() {
		log.info("findPublishedTutorials");
		return tutorialRepository.findByPublished(true);
	}

}
