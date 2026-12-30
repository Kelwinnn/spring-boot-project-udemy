package br.com.kelwin.service;

import br.com.kelwin.dto.PersonDTO;
import br.com.kelwin.exception.ResourceNotFoundException;
import br.com.kelwin.mapper.PersonMapper;
import br.com.kelwin.model.Person;
import br.com.kelwin.repository.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class PersonService {

    private final AtomicLong counter = new AtomicLong();
    @Autowired
    private PersonRepository repository;
    private Logger logger = LoggerFactory.getLogger(PersonService.class.getName());
    @Autowired
    private PersonMapper mapper;


    public PersonDTO findById(Long id){
        logger.info("Finding one Person!");
        var entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No records found for this Id!"));

        return mapper.toDTO(entity);
    }

    public List<PersonDTO> findAll(){
        logger.info("Finding one Person!");
        return mapper.toDTOList(repository.findAll());
    }

    public PersonDTO create(PersonDTO person) {
        logger.info("Creating one Person!");
        var entity = mapper.toEntity(person);

        return mapper.toDTO(repository.save(entity));
    }

    public PersonDTO update(PersonDTO person) {
        logger.info("Updating one Person!");
        Person entity = repository.findById(person.getId())
                .orElseThrow(() -> new ResourceNotFoundException("No records found for this Id!"));
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());
        return mapper.toDTO(repository.save(entity));
    }

    public void delete(Long id) {
        logger.info("deleting one Person!");
        Person entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No records found for this Id!"));
        repository.delete(entity);

    }
}
