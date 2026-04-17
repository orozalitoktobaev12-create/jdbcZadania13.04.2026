package org.example.service.serviceImpl;

import model.Person;
import org.example.dao.PersonDao;
import org.example.dao.daoImpl.PersonDaoImpl;
import org.example.service.PersonService;

import java.util.List;

public class PersonServiceImpl  implements PersonService {
    PersonDao personDao=new PersonDaoImpl();
    @Override
    public void createTablePersons() {
         personDao.createTablePersons() ;
    }

    @Override
    public void insertPerson(Person person) {
        personDao.insertPerson(person);

    }

    @Override
    public void updatePerson(Long id, Person person) {

        personDao.updatePerson(id, person);

        System.out.println("Озгордууу  ");

    }

    @Override
    public Person findPersonById(Long id) {
        return personDao.findPersonById(id);

    }

    @Override
    public  void deletePersonById(Long id) {
        personDao.deletePersonById(id);


    }

    @Override
    public List<Person> findAllPersons() {
    return   personDao.findAllPersons();
    }
}
