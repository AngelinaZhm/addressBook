package org.example.demo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CollectionAddressBook implements AddressBook {

    private ObservableList<Person> personList = FXCollections.observableArrayList();


    @Override
    public void add(Person person) {
        personList.add(person);
    }

    @Override
    public void edit(Person person) {

    }

    @Override
    public void delete(Person person) {
        personList.remove(person);
    }
    public ObservableList<Person> getPersonList() {
        return personList;
    }

    public void print() {
        int number = 0;
        System.out.println();
        for (Person person : personList) {
            number++;
            System.out.println(number + ") ПІП: " + person.getPip() + "; Teлефон: " + person.getPhone());
        }
    }
public void fillTestData() {
        personList.add(new Person("Іванов Іван Іванович", "0991234567"));
        personList.add(new Person("Петров Петро Петрович", "0987654321"));
        personList.add(new Person("Сидорова Олена Олексіївна", "0971122334"));
        personList.add(new Person("Коваленко Андрій Сергійович", "0964455667"));
        personList.add(new Person("Мельник Катерина Вікторівна", "0957788990"));
    }
}
