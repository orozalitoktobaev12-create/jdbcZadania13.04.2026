package org.example.dao.daoImpl;


import enums.Gender;
import model.Person;
import org.example.config.DatabaseConfig;
import org.example.dao.PersonDao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static java.lang.String.valueOf;

public class PersonDaoImpl implements PersonDao {
    private final Connection connection = DatabaseConfig.getConnection();

    @Override
    public void createTablePersons() {
        try {


            Statement statement = connection.createStatement();
            statement.executeUpdate("" +
                    "create  table  if not exists   persons(" +
                    "id serial primary key ," +
                    "name  varchar," +
                    "age int ," +
                    "gender    varchar," +
                    "email  varchar)"
            );


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void insertPerson(Person person) {
        try {


            PreparedStatement preparedStatement = connection.prepareStatement("" +
                    "insert into persons(" +
                    " name, age,gender, email) values " +
                    "(?,?,?,?)");

            preparedStatement.setString(1, person.getName());
            preparedStatement.setInt(2, person.getAge());
            preparedStatement.setString(3, valueOf(person.getGender()));
            preparedStatement.setString(4, person.getEmail());

            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


    }

    @Override
    public void updatePerson(Long id, Person person) {


        try {
            PreparedStatement preparedStatement = connection.prepareStatement("update  persons set   name=?, age=?, gender=?, email=?  where  id=?");
            preparedStatement.setString(1, person.getName());
            preparedStatement.setInt(2, person.getAge());
            preparedStatement.setString(4, valueOf(person.getGender()));
            preparedStatement.setString(3, person.getEmail());
            preparedStatement.setLong(5, id);
            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            System.out.println(e.getMessage());

        }
    }

    @Override
    public Person findPersonById(Long id) {

        String as = "select* from persons where id=?";
        try (Connection connection1 = DatabaseConfig.getConnection();
             PreparedStatement preparedStatement = connection1.prepareStatement(as)) {
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return new Person(
                        resultSet.getLong("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("age"),
                        Gender.valueOf(resultSet.getString("gender").toUpperCase()),
                        resultSet.getString("email"));


            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());


        }
        return null;

    }


    @Override
    public void deletePersonById(Long id) {

        try {

            PreparedStatement preparedStatement = connection.prepareStatement("delete from persons where id=?");
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public List<Person> findAllPersons() {
        List<Person> personList = new ArrayList<>();
        String s = "select * from persons";
        try {

            PreparedStatement preparedStatement = connection.prepareStatement(s);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Person person = new Person();
                person.setName(resultSet.getString("name"));
                person.setAge(resultSet.getInt("age"));
                person.setGender(Gender.valueOf(resultSet.getString("gender")));
                person.setEmail(resultSet.getString("email"));
                personList.add(person);

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return personList;

    }
}
