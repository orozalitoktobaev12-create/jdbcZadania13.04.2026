package org.example;

import enums.Gender;
import model.Person;
import org.example.config.DatabaseConfig;
import org.example.service.PersonService;
import org.example.service.serviceImpl.PersonServiceImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

       PersonService personService=new PersonServiceImpl();
       // personService.createTablePersons();
       // personService.insertPerson(new Person("Гулмира",17, Gender.FEMALE,"гулмира@gmail.com"));
       // personService.updatePerson(1L,new Person("Azamat",19,Gender.MALE,"munar@gmail.com"));
        // System.out.println(personService.findPersonById(1L));
       // personService.deletePersonById(1L);
       // System.out.println(personService.findAllPersons());


    }
}
