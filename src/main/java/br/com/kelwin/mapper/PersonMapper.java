package br.com.kelwin.mapper;


import br.com.kelwin.dto.PersonDTO;
import br.com.kelwin.model.Person;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    PersonDTO toDTO(Person person);

    Person toEntity(PersonDTO personDTO);

    List<PersonDTO> toDTOList(List<Person> people);

    List<Person> toEntityList(List<PersonDTO> peopleDTO);
}
